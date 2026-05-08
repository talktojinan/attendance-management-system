package com.example.Attendanceapp.model;

import java.time.LocalDate;

import com.example.Attendanceapp.enums.Attendancestatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Attendance {
     
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int attendanceid;
    
     private  LocalDate date;
     
     @Enumerated(EnumType.STRING)
     private Attendancestatus status;
     
     @ManyToOne
     @JoinColumn(name="userid",nullable=false)
     private User user;
      
     public Attendance(){
    	 
     }
     
     public Attendance(LocalDate date,Attendancestatus status,User user){
    	 this.date=date;
    	 this.status=status;
    	 this.user=user;
    	 
     }
     
     
	 public int getAttendanceid() {
		return attendanceid;
	}

	
	 public LocalDate getDate() {
		 return date;
	 }

	 public void setDate(LocalDate date) {
		 this.date = date;
	 }

	 public Attendancestatus getStatus() {
		 return status;
	 }

	 public void setStatus(Attendancestatus status) {
		 this.status = status;
	 }

	 public User getUser() {
		 return user;
	 }

	 public void setUser(User user) {
		 this.user = user;
	 }
	 
	 
     
}
