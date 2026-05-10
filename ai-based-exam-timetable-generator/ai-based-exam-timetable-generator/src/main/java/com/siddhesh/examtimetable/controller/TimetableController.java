package com.siddhesh.examtimetable.controller;

import com.siddhesh.examtimetable.entity.TimetableEntry;
import com.siddhesh.examtimetable.service.TimetableService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/timetable")
@CrossOrigin(origins = "*")
public class TimetableController {

    private final TimetableService timetableService;

    public TimetableController(TimetableService timetableService) {
        this.timetableService = timetableService;
    }

    @GetMapping
    public List<TimetableEntry> getAllTimetableEntries() {
        return timetableService.getAllTimetables();
    }

    @PostMapping("/generate")
    public ResponseEntity<?> generateTimetable() {
        try {
            return ResponseEntity.ok(timetableService.generateTimetable());
        } catch (IllegalStateException ex) {
            return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> clearTimetable() {
        timetableService.clearTimetable();
        return ResponseEntity.noContent().build();
    }
}
