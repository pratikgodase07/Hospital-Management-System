
package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Patient;
import com.hms.Hospital_Management_System.Repository.PatientRepository;
import com.hms.Hospital_Management_System.DTO.PatientAssociationsResponse;
import com.hms.Hospital_Management_System.Exception.ResourceNotFoundException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatientAssociationService {

    private final JdbcTemplate jdbcTemplate;
    private final PatientRepository patientRepository;

    public PatientAssociationService(
            JdbcTemplate jdbcTemplate,
            PatientRepository patientRepository) {

        this.jdbcTemplate = jdbcTemplate;
        this.patientRepository = patientRepository;
    }

    private LocalDateTime convertTimestamp(Timestamp timestamp) {
        return timestamp == null ? null : timestamp.toLocalDateTime();
    }

    public PatientAssociationsResponse getAssociations(Integer patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with SSN: " + patientId));

        // 1. Primary Physician

        String physicianSql = """
                SELECT p.Name, p.Position
                FROM Patient pt
                JOIN Physician p ON pt.PCP = p.EmployeeID
                WHERE pt.SSN = ?
                """;

        List<PatientAssociationsResponse.PhysicianInfo> physicianList =
                jdbcTemplate.query(physicianSql, (rs, rowNum) ->
                        new PatientAssociationsResponse.PhysicianInfo(
                                rs.getString("Name"),
                                rs.getString("Position")
                        ), patientId);

        PatientAssociationsResponse.PhysicianInfo physician =
                physicianList.isEmpty() ? null : physicianList.get(0);

        // 2. Appointments

        String appointmentSql = """
                SELECT a.Starto, a.Endo,
                       p.Name AS PhysicianName,
                       n.Name AS NurseName,
                       a.ExaminationRoom
                FROM Appointment a
                JOIN Physician p ON a.Physician = p.EmployeeID
                LEFT JOIN Nurse n ON a.PrepNurse = n.EmployeeID
                WHERE a.Patient = ?
                ORDER BY a.Starto
                """;

        List<PatientAssociationsResponse.AppointmentInfo> appointments =
                jdbcTemplate.query(appointmentSql, (rs, rowNum) ->
                        new PatientAssociationsResponse.AppointmentInfo(
                                convertTimestamp(rs.getTimestamp("Starto")),
                                convertTimestamp(rs.getTimestamp("Endo")),
                                rs.getString("PhysicianName"),
                                rs.getString("NurseName"),
                                rs.getString("ExaminationRoom")
                        ), patientId);

        // 3. Prescriptions

        String prescriptionSql = """
                SELECT m.Name AS MedicationName,
                       m.Brand,
                       pr.Dose,
                       pr.Date,
                       p.Name AS PhysicianName
                FROM Prescribes pr
                JOIN Medication m ON pr.Medication = m.Code
                JOIN Physician p ON pr.Physician = p.EmployeeID
                WHERE pr.Patient = ?
                ORDER BY pr.Date DESC
                """;

        List<PatientAssociationsResponse.PrescriptionInfo> prescriptions =
                jdbcTemplate.query(prescriptionSql, (rs, rowNum) ->
                        new PatientAssociationsResponse.PrescriptionInfo(
                                rs.getString("MedicationName"),
                                rs.getString("Brand"),
                                rs.getString("Dose"),
                                convertTimestamp(rs.getTimestamp("Date")),
                                rs.getString("PhysicianName")
                        ), patientId);

        // 4. Hospital Stays

        String staySql = """
                SELECT s.StayStart,
                       s.StayEnd,
                       r.RoomNumber,
                       r.RoomType
                FROM Stay s
                JOIN Room r ON s.Room = r.RoomNumber
                WHERE s.Patient = ?
                ORDER BY s.StayStart DESC
                """;

        List<PatientAssociationsResponse.StayInfo> stays =
                jdbcTemplate.query(staySql, (rs, rowNum) ->
                        new PatientAssociationsResponse.StayInfo(
                                convertTimestamp(rs.getTimestamp("StayStart")),
                                convertTimestamp(rs.getTimestamp("StayEnd")),
                                rs.getInt("RoomNumber"),
                                rs.getString("RoomType")
                        ), patientId);

        // 5. Procedures

        String procedureSql = """
                SELECT pr.Name AS ProcedureName,
                       u.DateUndergoes,
                       p.Name AS PhysicianName,
                       n.Name AS NurseName
                FROM Undergoes u
                JOIN Procedures pr ON u.Procedures = pr.Code
                JOIN Physician p ON u.Physician = p.EmployeeID
                LEFT JOIN Nurse n ON u.AssistingNurse = n.EmployeeID
                WHERE u.Patient = ?
                ORDER BY u.DateUndergoes DESC
                """;

        List<PatientAssociationsResponse.ProcedureInfo> procedures =
                jdbcTemplate.query(procedureSql, (rs, rowNum) ->
                        new PatientAssociationsResponse.ProcedureInfo(
                                rs.getString("ProcedureName"),
                                convertTimestamp(rs.getTimestamp("DateUndergoes")),
                                rs.getString("PhysicianName"),
                                rs.getString("NurseName")
                        ), patientId);

        return new PatientAssociationsResponse(
                patient.getName(),
                physician,
                appointments,
                prescriptions,
                stays,
                procedures
        );
    }
}
