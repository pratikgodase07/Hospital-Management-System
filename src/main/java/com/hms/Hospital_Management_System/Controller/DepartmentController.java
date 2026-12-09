
package com.hms.Hospital_Management_System.Controller;

import java.util.List;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.hms.Hospital_Management_System.DTO.DepartmentDTO;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse;

import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Service.DepartmentService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@AllArgsConstructor
public class DepartmentController {

    private final DepartmentService service;

    // 1. Get all departments
    @GetMapping
    public List<DepartmentDTO> getAllDepartments() {

        return service.getAllDepartments();
    }

    // 2. Get department by ID
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Integer id) {

        return service.getDepartmentById(id);
    }

    // 3. Get associated physicians
    @GetMapping("/{id}/associations")
    public DepartmentAssociationsResponse getAssociations(
            @PathVariable Integer id) {

        return service.getAssociations(id);
    }

    // 4. Add department
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Department addDepartment(
            @Valid @RequestBody Department department) {

        return service.addDepartment(department);
    }

    // 5. Update department
    @PutMapping("/{id}")
    public Department updateDepartment(
            @PathVariable Integer id,
            @Valid @RequestBody Department department) {

        return service.updateDepartment(id, department);
    }

    // 6. Delete department
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDepartment(@PathVariable Integer id) {

        service.deleteDepartment(id);
    }
}
