package com.sanket.examtimetable.repository;

import com.sanket.examtimetable.entity.TimetableEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TimetableRepository extends JpaRepository<TimetableEntry, Long> {
    List<TimetableEntry> findByExamDateAndTimeSlot(LocalDate examDate, String timeSlot);
    boolean existsByExamDateAndTimeSlotAndRoomNumber(LocalDate examDate, String timeSlot, String roomNumber);
    boolean existsByExamDateAndTimeSlotAndClassName(LocalDate examDate, String timeSlot, String className);
}
