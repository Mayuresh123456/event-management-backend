package com.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.User;
import com.Repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo ur;

	public void register(User user) {

        if(user.getRole()==null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        ur.save(user);
    }

	public String login(String email,String password) {

	    Optional<User> user = ur.findByEmail(email);

	    if(user.isPresent()) {

	        if(user.get().getPassword().equals(password)) {

	            return user.get().getRole();
	        }
	    }

	    return "Invalid";
	}

	public User getByEmail(String email) {
		// TODO Auto-generated method stub
		return ur.findByEmail(email).orElse(null);
	}
	
	
}
