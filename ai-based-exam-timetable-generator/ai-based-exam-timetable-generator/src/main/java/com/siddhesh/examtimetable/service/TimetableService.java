package com.siddhesh.examtimetable.service;

import com.siddhesh.examtimetable.entity.Room;
import com.siddhesh.examtimetable.entity.Subject;
import com.siddhesh.examtimetable.entity.TimetableEntry;
import com.siddhesh.examtimetable.repository.RoomRepository;
import com.siddhesh.examtimetable.repository.SubjectRepository;
import com.siddhesh.examtimetable.repository.TimetableRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TimetableService {

    private final SubjectRepository subjectRepository;
    private final RoomRepository roomRepository;
    private final TimetableRepository timetableRepository;

    public TimetableService(SubjectRepository subjectRepository,
                            RoomRepository roomRepository,
                            TimetableRepository timetableRepository) {
        this.subjectRepository = subjectRepository;
        this.roomRepository = roomRepository;
        this.timetableRepository = timetableRepository;
    }

    @Transactional
    public List<TimetableEntry> generateTimetable() {
        List<Subject> subjects = subjectRepository.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Subject::getStudentCount).reversed())
                .toList();

        List<Room> rooms = roomRepository.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Room::getCapacity))
                .toList();

        if (subjects.isEmpty()) {
            throw new IllegalStateException("No subjects found. Please add subjects first.");
        }
        if (rooms.isEmpty()) {
            throw new IllegalStateException("No rooms found. Please add rooms first.");
        }

        timetableRepository.deleteAll();

        List<LocalDate> examDates = buildExamDates(LocalDate.now().plusDays(1), 10);
        List<String> slots = List.of("09:00 AM - 12:00 PM", "02:00 PM - 05:00 PM");
        List<TimetableEntry> generated = new ArrayList<>();

        for (Subject subject : subjects) {
            boolean scheduled = false;
            Room suitableRoom = findSuitableRoom(subject.getStudentCount(), rooms);
            if (suitableRoom == null) {
                throw new IllegalStateException("No room available with sufficient capacity for subject: " + subject.getSubjectCode());
            }

            for (LocalDate date : examDates) {
                for (String slot : slots) {
                    boolean classConflict = timetableRepository.existsByExamDateAndTimeSlotAndClassName(date, slot, subject.getClassName());
                    boolean roomConflict = timetableRepository.existsByExamDateAndTimeSlotAndRoomNumber(date, slot, suitableRoom.getRoomNumber());

                    if (!classConflict && !roomConflict) {
                        TimetableEntry entry = new TimetableEntry();
                        entry.setSubjectCode(subject.getSubjectCode());
                        entry.setSubjectName(subject.getSubjectName());
                        entry.setDepartment(subject.getDepartment());
                        entry.setClassName(subject.getClassName());
                        entry.setExamDate(date);
                        entry.setTimeSlot(slot);
                        entry.setRoomNumber(suitableRoom.getRoomNumber());
                        generated.add(timetableRepository.save(entry));
                        scheduled = true;
                        break;
                    }
                }
                if (scheduled) break;
            }

            if (!scheduled) {
                throw new IllegalStateException("Could not schedule subject: " + subject.getSubjectCode() + ". Increase days, slots, or rooms.");
            }
        }

        return generated;
    }

    public List<TimetableEntry> getAllTimetables() {
        return timetableRepository.findAll();
    }

    public void clearTimetable() {
        timetableRepository.deleteAll();
    }

    private Room findSuitableRoom(int studentCount, List<Room> rooms) {
        return rooms.stream()
                .filter(room -> room.getCapacity() >= studentCount)
                .findFirst()
                .orElse(null);
    }

    private List<LocalDate> buildExamDates(LocalDate startDate, int totalDays) {
        List<LocalDate> dates = new ArrayList<>();
        LocalDate current = startDate;
        while (dates.size() < totalDays) {
            if (current.getDayOfWeek() != DayOfWeek.SATURDAY && current.getDayOfWeek() != DayOfWeek.SUNDAY) {
                dates.add(current);
            }
            current = current.plusDays(1);
        }
        return dates;
    }
}
