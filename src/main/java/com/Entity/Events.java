package com.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Events {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer eventid;
	
	private String eventname;
	
	private String location;
	
	private String details;
	
	private LocalDate eventdate;

	public Integer getEventid() {
		return eventid;
	}

	public void setEventid(Integer eventid) {
		this.eventid = eventid;
	}

	public String getEventname() {
		return eventname;
	}

	public void setEventname(String eventname) {
		this.eventname = eventname;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	@Override
	public String toString() {
		return "Events [eventid=" + eventid + ", eventname=" + eventname + ", location=" + location + ", details="
				+ details + "]";
	}

	public Events(Integer eventid, String eventname, String location, String details) {
		super();
		this.eventid = eventid;
		this.eventname = eventname;
		this.location = location;
		this.details = details;
	}

	public Events() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
