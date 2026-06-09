package com.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@ManyToOne
	private User user;

	@ManyToOne
	private Events event;

	private LocalDateTime bookingTime;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Events getEvent() {
		return event;
	}

	public void setEvent(Events event) {
		this.event = event;
	}

	public LocalDateTime getBookingTime() {
		return bookingTime;
	}

	public void setBookingTime(LocalDateTime bookingTime) {
		this.bookingTime = bookingTime;
	}

	@Override
	public String toString() {
		return "Booking [id=" + id + ", user=" + user + ", event=" + event + ", bookingTime=" + bookingTime + "]";
	}

	public Booking(Integer id, User user, Events event, LocalDateTime bookingTime) {
		super();
		this.id = id;
		this.user = user;
		this.event = event;
		this.bookingTime = bookingTime;
	}

	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
}
