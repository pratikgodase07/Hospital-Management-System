package com.hms.Hospital_Management_System.Controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.hms.Hospital_Management_System.DTO.DepartmentDTO;
import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Service.DepartmentService;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse;
import com.hms.Hospital_Management_System.Service.DepartmentAssociationService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@AllArgsConstructor
public class DepartmentController {

    private final DepartmentService service;
    private final DepartmentAssociationService associationService;
    
    // Get all departments
@GetMapping
    public List<DepartmentDTO> getAllDepartments() {

    return service.getAllDepartments();
    }
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Integer id) {
        return service.getDepartmentById(id);
    }

    @GetMapping("/{id}/associations")
    public DepartmentAssociationsResponse getAssociations(
            @PathVariable Integer id) {

        return associationService.getAssociations(id);
    }

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Department addDepartment(@Valid @RequestBody Department department) {
   
    return service.addDepartment(department);
}
@PutMapping("/{id}")
public Department updateDepartment(@PathVariable Integer id,@Valid  @RequestBody Department department) {

    return service.updateDepartment(id, department);
}
@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public String deleteDepartment(@PathVariable Integer id) {

    service.deleteDepartment(id);

    return "Department deleted successfully";
}
}