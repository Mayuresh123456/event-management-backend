package com.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Booking;
import com.Entity.Events;
import com.Entity.User;
import com.Repository.BookingRepos;
import com.Repository.EventRepo;
import com.Repository.UserRepo;

@Service
public class BookingService {

	 @Autowired
	    private BookingRepos br;

	    @Autowired
	    private UserRepo ur;

	    @Autowired
	    private EventRepo er;

	    public String bookEvent(Integer userId,Integer eventId) {

	        User user = ur.findById(userId).orElse(null);

	        Events event = er.findById(eventId).orElse(null);

	        if(user == null || event == null) {
	            return "User or Event not found";
	        }

	        Booking booking = new Booking();

	        booking.setUser(user);
	        booking.setEvent(event);
	        booking.setBookingTime(LocalDateTime.now());

	        br.save(booking);

	        return "Event Booked Successfully";
	    }

	    public List<Booking> getUsersByEvent(Integer eventId){

	        return br.findByEvent_Eventid(eventId);
	    }
	
	
}
