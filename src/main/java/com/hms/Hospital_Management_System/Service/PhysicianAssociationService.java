package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.DTO.PhysicianAssociationsResponse;
import com.hms.Hospital_Management_System.Entity.Physician;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;
import com.hms.Hospital_Management_System.Exception.ResourceNotFoundException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhysicianAssociationService {

    private final JdbcTemplate jdbcTemplate;
    private final PhysicianRepository physicianRepository;

    public PhysicianAssociationService(
            JdbcTemplate jdbcTemplate,
            PhysicianRepository physicianRepository) {

        this.jdbcTemplate = jdbcTemplate;
        this.physicianRepository = physicianRepository;
    }

    public PhysicianAssociationsResponse getAssociations(Integer id) {

        Physician physician = physicianRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Physician not found with ID: " + id));

        // 1. Affiliated Departments

        String departmentSql = """
                SELECT DISTINCT d.Name
                FROM Department d
                JOIN Affiliated_With a
                    ON d.DepartmentID = a.Department
                WHERE a.Physician = ?
                """;

        List<String> departments = jdbcTemplate.queryForList(
                departmentSql,
                String.class,
                id
        );

        // 2. Certified Procedures

        String procedureSql = """
                SELECT DISTINCT p.Name
                FROM Procedures p
                JOIN Trained_In t
                    ON p.Code = t.Treatment
                WHERE t.Physician = ?
                """;

        List<String> procedures = jdbcTemplate.queryForList(
                procedureSql,
                String.class,
                id
        );

        return new PhysicianAssociationsResponse(
                physician.getName(),
                physician.getPosition(),
                departments,
                procedures
        );
    }
}