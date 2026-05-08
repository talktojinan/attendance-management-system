package com.example.Attendanceapp.dto;

import java.time.LocalDate;

import com.example.Attendanceapp.enums.Attendancestatus;

public class AttendanceDTO {
	private int userid;
	private LocalDate date;
	private String status;
	
public AttendanceDTO(){
	
}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
