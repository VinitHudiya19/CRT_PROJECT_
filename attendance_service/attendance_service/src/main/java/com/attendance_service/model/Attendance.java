package com.attendance_service.model;

import jakarta.persistence.*;

@Entity
@Table(name="attendance")
public class Attendance {

    @Id
    @Column(name="employee_id")
    private int employeeId;

    @Column(name="days_present")
    private int daysPresent;

    public Attendance() {
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getDaysPresent() {
        return daysPresent;
    }
}