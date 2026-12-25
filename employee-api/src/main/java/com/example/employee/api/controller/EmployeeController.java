package com.example.employee.api.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    @GetMapping("/api/get")
    public String getEmployees() {
        return "Employee API: Alice, Bob, Charlie";
    }

    @PostMapping("/api/create")
    public String createEmployee() {
        return "Employee created successfully";
    }

    @PutMapping("/api/update")
    public String employeeUpdate() {
        return "Employee updated successfully";
    }

    @DeleteMapping("/api/delete")
    public String delete() {
        return "Employee deleted successfully";
    }
}
