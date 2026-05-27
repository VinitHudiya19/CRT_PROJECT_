package com.employee_service.controller;

import com.employee_service.model.Employee;
import com.employee_service.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @GetMapping("/{id}")
    public Employee getEmployee(
            @PathVariable int id) {

        return repository.findById(id).orElse(null);
    }
}