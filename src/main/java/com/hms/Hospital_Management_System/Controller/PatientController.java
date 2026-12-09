
package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.Entity.Patient;
import com.hms.Hospital_Management_System.DTO.PatientResponseDTO;
import com.hms.Hospital_Management_System.Service.PatientService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    // Get all patients
    @GetMapping
    public List<PatientResponseDTO> getAllPatients() {
        return service.getAllPatients();
    }

    // Get patient by SSN (internal identifier)
    @GetMapping("/{id}")
    public PatientResponseDTO getPatientById(
            @PathVariable("id") Integer id) {
        return service.getPatientById(id);
    }

    // Add patient
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.addPatient(patient);
    }

    // Update patient using SSN
    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable("id") Integer id,
            @RequestBody Patient patient) {
        return service.updatePatient(id, patient);
    }
}
