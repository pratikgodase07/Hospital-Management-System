package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Nurse;
import com.hms.Hospital_Management_System.Repository.NurseRepository;
import com.hms.Hospital_Management_System.DTO.NurseAssociationsResponse;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NurseAssociationService {

    private final JdbcTemplate jdbcTemplate;
    private final NurseRepository nurseRepository;

    public NurseAssociationService(
            JdbcTemplate jdbcTemplate,
            NurseRepository nurseRepository) {

        this.jdbcTemplate = jdbcTemplate;
        this.nurseRepository = nurseRepository;
    }

    public Optional<NurseAssociationsResponse> getAssociations(
            Integer nurseId) {

        // Check whether nurse exists
        Optional<Nurse> nurseOptional =
                nurseRepository.findById(nurseId);

        if (nurseOptional.isEmpty()) {
            return Optional.empty();
        }

        Nurse nurse = nurseOptional.get();

        // Get associated appointments
        String appointmentSql = """
                SELECT AppointmentID
                FROM Appointment
                WHERE PrepNurse = ?
                ORDER BY AppointmentID
                """;

        List<String> appointments = jdbcTemplate.query(
                appointmentSql,
                (rs, rowNum) -> rs.getString("AppointmentID"),
                nurseId
        );

        // Get assisted procedure names
        String procedureSql = """
                SELECT p.Name
                FROM Undergoes u
                JOIN Procedures p
                ON u.Procedures = p.Code
                WHERE u.AssistingNurse = ?
                ORDER BY p.Name
                """;

        List<String> procedures = jdbcTemplate.query(
                procedureSql,
                (rs, rowNum) -> rs.getString("Name"),
                nurseId
        );

        return Optional.of(
                new NurseAssociationsResponse(
                        nurse.getName(),
                        nurse.getPosition(),
                        appointments,
                        procedures
                )
        );
    }
}