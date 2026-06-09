package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Events;
import com.Repository.EventRepo;

@Service
public class EventsService {

	@Autowired
	private EventRepo er;
	
	
	public void datainsert(Events s) {
		// TODO Auto-generated method stub
		er.save(s);
	}


	public List<Events> getallevents() {
		// TODO Auto-generated method stub
		return er.findAll();
	}
	
	
	
	

}
