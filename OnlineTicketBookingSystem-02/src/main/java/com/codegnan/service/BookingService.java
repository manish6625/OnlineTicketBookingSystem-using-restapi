package com.codegnan.service;

import java.util.List;

import com.codegnan.entity.Booking;

public interface BookingService {
	public Booking add(Booking name);// create or save event objects
	// search the booking by id


	// delete the event using id
	public void delete(Integer eventid);

	public Booking update(Integer eventid, Booking name);

	public List<Booking> findAll();// show all events

	public Booking findById(Integer eventid);

}
