package com.officebooking.meetingroom.repository;

import com.officebooking.meetingroom.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> { }