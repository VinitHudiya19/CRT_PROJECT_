package com.attendance_service.repository;


import com.attendance_service.model.Attendance;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository
        extends JpaRepository<Attendance,Integer> {
}