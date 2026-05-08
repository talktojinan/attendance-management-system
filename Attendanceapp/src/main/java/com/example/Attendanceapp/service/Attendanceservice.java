package com.example.Attendanceapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Attendanceapp.dto.AttendanceDTO;
import com.example.Attendanceapp.enums.Attendancestatus;
import com.example.Attendanceapp.model.Attendance;
import com.example.Attendanceapp.model.User;
import com.example.Attendanceapp.repository.Attendancerepo;
import com.example.Attendanceapp.repository.Userrepo;

@Service
public class Attendanceservice {
	
	@Autowired
	private Userrepo userrepo;

	@Autowired
	private Attendancerepo attendancerepo;
	
	
	
	public Attendance markattendance(AttendanceDTO dto) {
		
	    User user =userrepo.findById(dto.getUserid()) .orElseThrow(() -> new RuntimeException("User not found"));

	    
        Attendance attendance=new Attendance();
		attendance.setUser(user);
		attendance.setDate(dto.getDate());
		attendance.setStatus(Attendancestatus.valueOf(dto.getStatus().toUpperCase()));
		
		return attendancerepo.save(attendance);
	}



	public Attendance getattendance(int userid) {
		
	    User user =userrepo.findById (userid) .orElseThrow(() -> new RuntimeException("User not found"));
		return attendancerepo.findByUser(user).orElseThrow(() -> new RuntimeException("Attendance not found"));
	}

	
	
}
