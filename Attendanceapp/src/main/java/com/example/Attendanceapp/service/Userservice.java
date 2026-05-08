package com.example.Attendanceapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Attendanceapp.model.User;
import com.example.Attendanceapp.repository.Userrepo;

@Service
public class Userservice {

	@Autowired
	private Userrepo userrepo;
	
	public User createuser(User user) {
	
		return userrepo.save(user);
	}

	public User getuser(int id) {
		return userrepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
	}

	
	
	
	

}
