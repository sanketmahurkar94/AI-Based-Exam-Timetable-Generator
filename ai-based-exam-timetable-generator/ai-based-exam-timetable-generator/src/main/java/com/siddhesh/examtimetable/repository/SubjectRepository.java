package com.siddhesh.examtimetable.repository;

import com.siddhesh.examtimetable.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
