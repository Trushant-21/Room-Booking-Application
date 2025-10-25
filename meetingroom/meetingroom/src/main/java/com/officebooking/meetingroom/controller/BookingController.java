package com.officebooking.meetingroom.controller;

import com.officebooking.meetingroom.model.Booking;
import com.officebooking.meetingroom.model.Room;
import com.officebooking.meetingroom.model.User;
import com.officebooking.meetingroom.repository.BookingRepository;
import com.officebooking.meetingroom.repository.RoomRepository;
import com.officebooking.meetingroom.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin("*")
public class BookingController {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public BookingController(BookingRepository bookingRepository, RoomRepository roomRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    // Get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    
    // Get bookings by user
    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Integer userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return bookingRepository.findAll().stream().filter(b -> b.getUser().equals(user)).toList();
    }

    // Create a booking
    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        // Fetch Room & User from DB
        Room room = roomRepository.findById(booking.getRoom().getId()).orElseThrow();
        User user = userRepository.findById(booking.getUser().getId()).orElseThrow();

        // Check time slot conflict
        List<Booking> existingBookings = bookingRepository.findByRoomAndBookingDate(room, booking.getBookingDate());
        LocalTime newStart = booking.getStartTime();
        LocalTime newEnd = booking.getEndTime();

        for (Booking b : existingBookings) {
            if (!b.getStatus().equals(Booking.Status.CANCELLED)) {
                if (newStart.isBefore(b.getEndTime()) && newEnd.isAfter(b.getStartTime())) {
                    throw new RuntimeException("Room already booked for this time slot");
                }
            }
        }

        booking.setRoom(room);
        booking.setUser(user);
        return bookingRepository.save(booking);
    }

    // Cancel a booking
    @PutMapping("/cancel/{id}")
    public Booking cancelBooking(@PathVariable Integer id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        booking.setStatus(Booking.Status.CANCELLED);
        return bookingRepository.save(booking);
    }
}
