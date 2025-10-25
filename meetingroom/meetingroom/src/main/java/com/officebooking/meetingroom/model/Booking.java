package com.officebooking.meetingroom.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;



//@Entity
//public class Booking {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name="room_id")
//    private Room room;
//
//    
//    private LocalDate bookingDate;
//    private LocalTime startTime;
//    private LocalTime endTime;
//
//    private String status; // CONFIRMED / CANCELLED
//
//    private String seatNumber; // <--- new column
//
//    // getters and setters
//    public String getSeatNumber() { return seatNumber; }
//    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
//}


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bookings")



public class Booking {
	
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "room_id")
	    private Room room;

	    private LocalDate bookingDate;
	    private LocalTime startTime;
	    private LocalTime endTime;
	    private String purpose;

	    @Enumerated(EnumType.STRING)
	    private Status status = Status.CONFIRMED;

	    public enum Status {
	        PENDING, CONFIRMED, CANCELLED
	    }

}

