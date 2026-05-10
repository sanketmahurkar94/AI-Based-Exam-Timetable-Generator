package com.siddhesh.examtimetable.repository;

import com.siddhesh.examtimetable.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
