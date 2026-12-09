
package com.hms.Hospital_Management_System.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;
import org.springframework.dao.DataIntegrityViolationException;
//import org.springframework.jdbc.core.JdbcTemplate;
import com.hms.Hospital_Management_System.DTO.DepartmentDTO;
import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Repository.DepartmentRepository;
import lombok.AllArgsConstructor;

import com.hms.Hospital_Management_System.DTO.DepartmentAssociationDTO;
import com.hms.Hospital_Management_System.Entity.Physician;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repository;
    private final PhysicianRepository physicianRepository;
    // Get all departments
    public List<DepartmentDTO> getAllDepartments() {
        return repository.findAll()
        .stream()
        .map(p -> new DepartmentDTO(
                p.getDepartmentId(),
                p.getName(),
                p.getHead()
        ))
        .toList();
    }

    // Get department by ID
    public Department getDepartmentById(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Department not found"));
    }

    // Add department
    public Department addDepartment(Department department) {

        if (department.getDepartmentId() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Department ID is required");
        }

        if (repository.existsById(department.getDepartmentId())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Department ID already exists");
        }

        // Check duplicate department name
        if(repository.existsByName(department.getName())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Department name already exists");
        }
        validateDepartmentHead(department.getHead());

        return repository.save(department);
    }

    // Update department
    public Department updateDepartment(Integer id, Department department) {

        Department existing = getDepartmentById(id);

        // Check duplicate name excluding current department
        if (repository.existsByNameAndDepartmentIdNot(
                department.getName(), id)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Department name already exists");
        }
        validateDepartmentHead(department.getHead());

        existing.setName(department.getName());
        existing.setHead(department.getHead());


        return repository.save(existing);
    }

    // Delete department

    public void deleteDepartment(Integer id) {

        Department existing = getDepartmentById(id);

        try {
            repository.delete(existing);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete department with related records");
        }
    }

    // validation
    /*private void validateDepartmentHead(Integer headId) {

        String sql = "SELECT COUNT(*) FROM Physician WHERE EmployeeID = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, headId);

        if (count == null || count == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Department head does not exist");
        }
    }*/

    private void validateDepartmentHead(Integer headId) {

        if (!physicianRepository.existsById(headId)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Department head does not exist");
        }
    }


    @Transactional(readOnly = true)
    public DepartmentAssociationDTO getDepartmentAssociations(Integer id) {

        Department department = getDepartmentById(id);

        List<String> physicianNames = department.getPhysicians()
                .stream()
                .map(Physician::getName)
                .sorted()
                .toList();

        return new DepartmentAssociationDTO(
                department.getDepartmentId(),
                department.getName(),
                physicianNames
        );
    }
}


