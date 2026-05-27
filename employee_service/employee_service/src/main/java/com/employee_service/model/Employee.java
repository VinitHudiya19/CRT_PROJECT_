package com.employee_service.model;

import jakarta.persistence.*;

@Entity
@Table(name="employee")
public class Employee {

    @Id
    private int id;

    private String name;

    @Column(name="salary_per_day")
    private double salaryPerDay;

    public Employee() {
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalaryPerDay() {
        return salaryPerDay;
    }
}