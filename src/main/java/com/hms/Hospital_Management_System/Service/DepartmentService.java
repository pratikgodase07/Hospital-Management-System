package com.hms.Hospital_Management_System.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Repository.DepartmentRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentService {
    private final DepartmentRepository repository;

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }
}
