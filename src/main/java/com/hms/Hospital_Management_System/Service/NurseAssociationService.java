package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.DTO.NurseAssociationsResponse;
import com.hms.Hospital_Management_System.Entity.Nurse;
import com.hms.Hospital_Management_System.Repository.NurseRepository;
import com.hms.Hospital_Management_System.Exception.ResourceNotFoundException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public NurseAssociationsResponse getAssociations(Integer id) {

        // Find Nurse
        Nurse nurse = nurseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Nurse not found with ID: " + id));


        // 1. ASSOCIATED PATIENTS

        String patientSql = """
                SELECT p.Name
                FROM Patient p
                JOIN Appointment a
                    ON p.SSN = a.Patient
                WHERE a.PrepNurse = ?

                UNION

                SELECT p.Name
                FROM Patient p
                JOIN Undergoes u
                    ON p.SSN = u.Patient
                WHERE u.AssistingNurse = ?
                """;

        List<String> patients = jdbcTemplate.queryForList(
                patientSql,
                String.class,
                id,
                id
        );


        // 2. ASSOCIATED APPOINTMENTS

        String appointmentSql = """
                SELECT CONCAT(
                    p.Name,
                    ' | ',
                    a.Starto,
                    ' to ',
                    a.Endo,
                    ' | Room: ',
                    a.ExaminationRoom
                )
                FROM Appointment a
                JOIN Patient p
                    ON a.Patient = p.SSN
                WHERE a.PrepNurse = ?
                ORDER BY a.Starto
                """;

        List<String> appointments = jdbcTemplate.queryForList(
                appointmentSql,
                String.class,
                id
        );


        // 3. ON-CALL DUTIES

        String onCallSql = """
                SELECT CONCAT(
                    'Floor: ',
                    BlockFloor,
                    ' | Block: ',
                    BlockCode,
                    ' | ',
                    OnCallStart,
                    ' to ',
                    OnCallEnd
                )
                FROM On_Call
                WHERE Nurse = ?
                ORDER BY OnCallStart
                """;

        List<String> onCalls = jdbcTemplate.queryForList(
                onCallSql,
                String.class,
                id
        );


        // 4. ASSOCIATED PROCEDURES

        String procedureSql = """
                SELECT DISTINCT p.Name
                FROM Undergoes u
                JOIN Procedures p
                    ON u.Procedures = p.Code
                WHERE u.AssistingNurse = ?
                ORDER BY p.Name
                """;

        List<String> procedures = jdbcTemplate.queryForList(
                procedureSql,
                String.class,
                id
        );


        // Return all associated records

        return new NurseAssociationsResponse(
                nurse.getName(),
                nurse.getPosition(),
                patients,
                appointments,
                onCalls,
                procedures
        );
    }
}