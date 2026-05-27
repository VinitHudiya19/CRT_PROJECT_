package com.attendance_service.controller;

import com.attendance_service.model.Attendance;
import com.attendance_service.repository.AttendanceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository repository;

    @GetMapping("/{id}")
    public Attendance getAttendance(
            @PathVariable int id) {

        return repository.findById(id).orElse(null);
    }
}