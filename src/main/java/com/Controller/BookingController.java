package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Booking;
import com.Service.BookingService;

@RestController
@RequestMapping("/booking")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bs;

    @PostMapping("/{userId}/{eventId}")
    public String bookEvent(
            @PathVariable Integer userId,
            @PathVariable Integer eventId) {

        return bs.bookEvent(userId, eventId);
    }

    @GetMapping("/event/{eventId}")
    public List<Booking> getUsersByEvent(
            @PathVariable Integer eventId) {

        return bs.getUsersByEvent(eventId);
    }
    
}
