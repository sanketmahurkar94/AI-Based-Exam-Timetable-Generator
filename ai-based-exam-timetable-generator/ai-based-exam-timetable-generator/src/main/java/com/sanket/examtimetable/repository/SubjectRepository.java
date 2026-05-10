package com.sanket.examtimetable.repository;

import com.sanket.examtimetable.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
