
package com.hms.Hospital_Management_System;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.server.ResponseStatusException;

import com.hms.Hospital_Management_System.DTO.DepartmentDTO;
import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Repository.DepartmentRepository;
import com.hms.Hospital_Management_System.Service.DepartmentService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DepartmentServiceTest {

    private DepartmentRepository repository;
    private JdbcTemplate jdbcTemplate;
    private DepartmentService service;

    @BeforeEach
    void setup() {

        repository = mock(DepartmentRepository.class);
        jdbcTemplate = mock(JdbcTemplate.class);

        service = new DepartmentService(
                repository, jdbcTemplate);
    }

    // Test 1: Get all departments
    @Test
    void testGetAllDepartments() {

        Department department =
                new Department(1, "General Medicine", 4);

        when(repository.findAll())
                .thenReturn(List.of(department));

        List<DepartmentDTO> result =
                service.getAllDepartments();

        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getDepartmentId());
        assertEquals("General Medicine",
                result.get(0).getName());
    }

    // Test 2: Get department by ID
    @Test
    void testGetDepartmentById() {

        Department department =
                new Department(1, "General Medicine", 4);

        when(repository.findById(1))
                .thenReturn(Optional.of(department));

        Department result = service.getDepartmentById(1);

        assertEquals("General Medicine", result.getName());
        assertEquals(4, result.getHead());
    }

    // Test 3: Department not found
    @Test
    void testDepartmentNotFound() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> service.getDepartmentById(999));

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());
    }

    // Test 4: Add department
    @Test
    void testAddDepartment() {

        Department department =
                new Department(4, "Cardiology", 2);

        when(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM Physician WHERE EmployeeID = ?",
                Integer.class, 2))
                .thenReturn(1);

        when(repository.save(department))
                .thenReturn(department);

        Department result = service.addDepartment(department);

        assertEquals("Cardiology", result.getName());

        verify(repository).save(department);
    }

    // Test 5: Duplicate department ID
    @Test
    void testDuplicateDepartmentId() {

        Department department =
                new Department(1, "Cardiology", 2);

        when(repository.existsById(1))
                .thenReturn(true);

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> service.addDepartment(department));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());
    }

    // Test 6: Duplicate department name
    @Test
    void testDuplicateDepartmentName() {

        Department department =
                new Department(4, "Surgery", 2);

        when(repository.existsByName("Surgery"))
                .thenReturn(true);

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> service.addDepartment(department));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());
    }

    // Test 7: Invalid department head
    @Test
    void testInvalidDepartmentHead() {

        Department department =
                new Department(4, "Cardiology", 999);

        when(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM Physician WHERE EmployeeID = ?",
                Integer.class, 999))
                .thenReturn(0);

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> service.addDepartment(department));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());
    }

    // Test 8: Update department
    @Test
    void testUpdateDepartment() {

        Department existing =
                new Department(4, "Cardiology", 2);

        Department updated =
                new Department(4, "Neurology", 5);

        when(repository.findById(4))
                .thenReturn(Optional.of(existing));

        when(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM Physician WHERE EmployeeID = ?",
                Integer.class, 5))
                .thenReturn(1);

        when(repository.save(existing))
                .thenReturn(existing);

        Department result =
                service.updateDepartment(4, updated);

        assertEquals("Neurology", result.getName());
        assertEquals(5, result.getHead());
    }

    // Test 9: Delete department
    @Test
    void testDeleteDepartment() {

        Department department =
                new Department(4, "Cardiology", 2);

        when(repository.findById(4))
                .thenReturn(Optional.of(department));

        service.deleteDepartment(4);

        verify(repository).delete(department);
    }

    // Test 10: Department deletion conflict
    @Test
    void testDeleteDepartmentConflict() {

        Department department =
                new Department(2, "Surgery", 7);

        when(repository.findById(2))
                .thenReturn(Optional.of(department));

        doThrow(new DataIntegrityViolationException(
                "Foreign key constraint"))
                .when(repository).delete(department);

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> service.deleteDepartment(2));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());
    }
}

