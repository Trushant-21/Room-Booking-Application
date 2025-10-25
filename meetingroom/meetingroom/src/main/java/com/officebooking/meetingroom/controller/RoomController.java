package com.officebooking.meetingroom.controller;

import com.officebooking.meetingroom.model.Room;
import com.officebooking.meetingroom.repository.RoomRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin("*")

public class RoomController {
	
	 private final RoomRepository roomRepository;

	    public RoomController(RoomRepository roomRepository) {
	        this.roomRepository = roomRepository;
	    }

	    @GetMapping
	    public List<Room> getAllRooms() {
	        return roomRepository.findAll();
	    }

	    @GetMapping("/{id}")
	    public Room getRoomById(@PathVariable Integer id) {
	        return roomRepository.findById(id).orElseThrow();
	    }

	    @PostMapping
	    public Room createRoom(@RequestBody Room room) {
	        return roomRepository.save(room);
	    }

}
