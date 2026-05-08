package com.example.Attendanceapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Attendanceapp.dto.AttendanceDTO;
import com.example.Attendanceapp.model.Attendance;
import com.example.Attendanceapp.service.Attendanceservice;
import com.example.Attendanceapp.service.Userservice;

@RestController
@RequestMapping("/attendance")
public class Attendancecontroller {
    
	@Autowired
	private Attendanceservice attendanceservice;

	
	@PostMapping("/id")
	public Attendance markattendance(@RequestBody AttendanceDTO dto ) 
	{
		return attendanceservice.markattendance(dto);
	}
	
    @GetMapping("/{userid}")
    public Attendance getattendance(@PathVariable int userid) {
		return attendanceservice.getattendance(userid);
    	
    }
}



