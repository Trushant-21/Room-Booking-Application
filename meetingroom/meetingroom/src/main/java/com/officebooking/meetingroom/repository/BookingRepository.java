package com.officebooking.meetingroom.repository;

import com.officebooking.meetingroom.model.Booking;
import com.officebooking.meetingroom.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByRoomAndBookingDate(Room room, LocalDate bookingDate);
    
}

