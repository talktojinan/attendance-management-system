package com.example.Attendanceapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Attendanceapp.model.Attendance;
import com.example.Attendanceapp.model.User;

public interface Attendancerepo extends JpaRepository< Attendance,Integer> {

	Optional<Attendance> findByUser(User user);

}

