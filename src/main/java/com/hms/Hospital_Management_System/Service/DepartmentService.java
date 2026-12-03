
package com.hms.Hospital_Management_System.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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


    public Department addDepartment(Department department) {

        if (department.getDepartmentId() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Department ID is required");
        }

        if (repository.existsById(department.getDepartmentId())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Department already exists");
        }

        return repository.save(department);
    }


    public Department updateDepartment(Integer id, Department department) {

        Department existing = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Department not found"));

        existing.setName(department.getName());
        existing.setHead(department.getHead());

        return repository.save(existing);
    }


    public void deleteDepartment(Integer id) {

        Department existing = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Department not found"));

        repository.delete(existing);
    }
}

