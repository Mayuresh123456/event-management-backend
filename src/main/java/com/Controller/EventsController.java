package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Events;
import com.Service.EventsService;

@RestController
@CrossOrigin(origins = "*")    
@RequestMapping("/events")
public class EventsController {

	 @Autowired
	    private EventsService es;

	    @GetMapping("/display")
	    public List<Events> getallevents() {

	        return es.getallevents();
	    }

	    @PostMapping("/insert")
	    public String datainsert(@RequestBody Events s) {

	        es.datainsert(s);

	        return "Data inserted successfully";
	    }
}
