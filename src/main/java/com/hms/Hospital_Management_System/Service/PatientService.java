
package com.hms_backend.patient;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Integer ssn) {
        return patientRepository.findById(ssn)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found: " + ssn));
    }

    public Patient addPatient(Patient patient) {
        if (patientRepository.existsById(patient.getSsn())) {
            throw new RuntimeException("Patient SSN already exists");
        }
        return patientRepository.save(patient);
    }

    public Patient updatePatient(Integer ssn, Patient updatedPatient) {
        Patient existing = getPatientById(ssn);

        existing.setName(updatedPatient.getName());
        existing.setAddress(updatedPatient.getAddress());
        existing.setPhone(updatedPatient.getPhone());
        existing.setInsuranceId(updatedPatient.getInsuranceId());
        existing.setPcp(updatedPatient.getPcp());

        return patientRepository.save(existing);
    }

    public void deletePatient(Integer ssn) {
        Patient existing = getPatientById(ssn);
        patientRepository.delete(existing);
    }
}
