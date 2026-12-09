
package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Patient;
import com.hms.Hospital_Management_System.DTO.PatientResponseDTO;
import com.hms.Hospital_Management_System.Repository.PatientRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    
    // Convert Entity into DTO
    private PatientResponseDTO convertToDTO(Patient patient) {
        return new PatientResponseDTO(
                patient.getSsn(),
                patient.getName(),
                patient.getAddress(),
                patient.getPhone(),
                patient.getInsuranceId(),
                patient.getPcp()
        );
    }
    // GET All Patients
    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // GET Patient By SSN
    public PatientResponseDTO getPatientById(Integer ssn) {
        Patient patient = patientRepository.findById(ssn)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found: " + ssn));

        return convertToDTO(patient);
    }

    // POST Add Patient - Original Entity
    public Patient addPatient(Patient patient) {
        if (patientRepository.existsById(patient.getSsn())) {
            throw new RuntimeException("Patient SSN already exists");
        }

        return patientRepository.save(patient);
    }

    // PUT Update Patient - Original Entity
    public Patient updatePatient(Integer ssn, Patient updatedPatient) {
        Patient existing = patientRepository.findById(ssn)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found: " + ssn));

        existing.setName(updatedPatient.getName());
        existing.setAddress(updatedPatient.getAddress());
        existing.setPhone(updatedPatient.getPhone());
        existing.setInsuranceId(updatedPatient.getInsuranceId());
        existing.setPcp(updatedPatient.getPcp());

        return patientRepository.save(existing);
    }
}
