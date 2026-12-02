package com.hms.Hospital_Management_System.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Service.DepartmentService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@AllArgsConstructor
public class DepartmentController {

    private final DepartmentService service;
    
    // Get all departments
    @GetMapping
    public List<Department> getAllDepartments() {
        return service.getAllDepartments();
    }
}