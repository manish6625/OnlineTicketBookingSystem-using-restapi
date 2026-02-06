package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.entity.Booking;
import com.codegnan.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
	private static final Logger log =
            LoggerFactory.getLogger(BookingController.class);

    private final BookingService bookingService;

	public BookingController(BookingService bookingService) {
	
		this.bookingService = bookingService;
	}
	@PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.add(booking);
    }

    // GET BY ID
    @GetMapping("/{eventid}")
    public Booking getBooking(@PathVariable Integer eventid) {
        return bookingService.findById(eventid);
    }

    // GET ALL
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.findAll();
    }

    // UPDATE
    @PutMapping("/{eventid}")
    public Booking updateBooking(
            @PathVariable Integer eventid,
            @RequestBody Booking name) {
        return bookingService.update(eventid, name);
    }

    // DELETE
    @DeleteMapping("/{eventid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable Integer eventid) {
    	bookingService.delete(eventid);
    }

}
