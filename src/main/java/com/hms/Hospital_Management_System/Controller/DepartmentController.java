package com.hms.Hospital_Management_System.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Service.DepartmentService;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationDTO;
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

    @GetMapping("/{id}/associations")
    public DepartmentAssociationDTO getDepartmentAssociations(
            @PathVariable Integer id) {

        return service.getDepartmentAssociations(id);
    }

@PostMapping
public Department addDepartment(@RequestBody Department department) {
   
    return service.addDepartment(department);
}
@PutMapping("/{id}")
public Department updateDepartment(@PathVariable Integer id, @RequestBody Department department) {

    return service.updateDepartment(id, department);
}
@DeleteMapping("/{id}")
public String deleteDepartment(@PathVariable Integer id) {

    service.deleteDepartment(id);

    return "Department deleted successfully";
}
}