package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.entity.Booking;
import com.codegnan.repository.BookingRepository;

@Service
public class BookingServiceImpl implements BookingService {
	
	private final BookingRepository bookingrepository;
	

	public BookingServiceImpl(BookingRepository bookingrepository) {
		super();
		this.bookingrepository = bookingrepository;
	}

	@Override
	public Booking add(Booking booking) {
		return bookingrepository.save(booking);
	}

	@Override
	public Booking findById(Integer eventid) {
		// TODO Auto-generated method stub
		Optional<Booking> optional =
				bookingrepository.findById(eventid);

        if (optional.isPresent()) {
            return optional.get();
        } else {
            throw new RuntimeException("booking Not Found");
        }	}

	@Override
	public void delete(Integer eventid) {

		Booking db=findById(eventid);
		bookingrepository.deleteById(db.getEventid());		
	}

	@Override
	public Booking update(Integer eventid, Booking name) {
		Booking db=findById(eventid);
		db.setName(name.getName());
		db.setDestination(name.getDestination());
		db.setDatetime(name.getDatetime());
		return bookingrepository.save(db) ;
	}

	@Override
	public List<Booking> findAll() {
		return bookingrepository.findAll();
	}

}
