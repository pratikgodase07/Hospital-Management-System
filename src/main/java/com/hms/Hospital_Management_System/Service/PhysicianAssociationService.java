
package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Physician;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;
import com.hms.Hospital_Management_System.DTO.PhysicianAssociationsResponse;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Optional<PhysicianAssociationsResponse> getAssociations(
            Integer physicianId) {

        // Check whether physician exists
        Optional<Physician> physicianOptional =
                physicianRepository.findById(physicianId);

        if (physicianOptional.isEmpty()) {
            return Optional.empty();
        }

        Physician physician = physicianOptional.get();

        // Get associated department names
        String departmentSql = """
                SELECT d.Name
                FROM Affiliated_With aw
                JOIN Department d
                ON aw.Department = d.DepartmentID
                WHERE aw.Physician = ?
                ORDER BY aw.PrimaryAffiliation DESC, d.Name
                """;

        List<String> departments = jdbcTemplate.query(
                departmentSql,
                (rs, rowNum) -> rs.getString("Name"),
                physicianId
        );

        // Get procedures the physician is trained in
        String procedureSql = """
                SELECT p.Name
                FROM Trained_In ti
                JOIN Procedures p
                ON ti.Treatment = p.Code
                WHERE ti.Physician = ?
                ORDER BY p.Name
                """;

        List<String> procedures = jdbcTemplate.query(
                procedureSql,
                (rs, rowNum) -> rs.getString("Name"),
                physicianId
        );

        return Optional.of(
                new PhysicianAssociationsResponse(
                        physician.getName(),
                        physician.getPosition(),
                        departments,
                        procedures
                )
        );
    }
}
