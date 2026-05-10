package com.sanket.examtimetable.repository;

import com.sanket.examtimetable.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
