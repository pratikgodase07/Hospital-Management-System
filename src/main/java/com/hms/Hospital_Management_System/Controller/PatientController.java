
package com.hms_backend.patient;

import com.hms_backend.patient.association.PatientAssociationService;
import com.hms_backend.patient.dto.PatientAssociationsResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;
    private final PatientAssociationService associationService;

    public PatientController(
            PatientService service,
            PatientAssociationService associationService) {
        this.service = service;
        this.associationService = associationService;
    }

    // Get all patients
    @GetMapping
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    // Get patient by SSN
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Integer id) {
        return service.getPatientById(id);
    }

    // Add new patient
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.addPatient(patient);
    }

    // Update patient
    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable Integer id,
            @RequestBody Patient patient) {
        return service.updatePatient(id, patient);
    }

    // Delete patient
    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Integer id) {
        service.deletePatient(id);
    }

    // Get patient associations
    @GetMapping("/{id}/associations")
    public PatientAssociationsResponse getAssociations(
            @PathVariable Integer id) {
        return associationService.getAssociations(id);
    }
}
