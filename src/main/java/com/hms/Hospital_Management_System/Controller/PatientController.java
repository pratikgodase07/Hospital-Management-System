
package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.Entity.Patient;
import com.hms.Hospital_Management_System.DTO.PatientAssociationsResponse;
import com.hms.Hospital_Management_System.DTO.PatientResponseDTO;
import com.hms.Hospital_Management_System.Service.PatientAssociationService;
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

    // GET All Patients - DTO
    @GetMapping
    public List<PatientResponseDTO> getAllPatients() {
        return service.getAllPatients();
    }

    // GET Patient By SSN - DTO
    @GetMapping("/{id}")
    public PatientResponseDTO getPatientById(@PathVariable Integer id) {
        return service.getPatientById(id);
    }

    // POST - Original Entity
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.addPatient(patient);
    }

    // PUT - Original Entity
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Integer id,
                                 @RequestBody Patient patient) {
        return service.updatePatient(id, patient);
    }
    
    @RestController
    @RequestMapping("/api/patients")
    public class PatientAssociationController {

        private final PatientAssociationService associationService;

        public PatientAssociationController(
                PatientAssociationService associationService) {

            this.associationService = associationService;
        }

        @GetMapping("/{patientId}/associations")
        public PatientAssociationsResponse getPatientAssociations(
                @PathVariable Integer patientId) {

            return associationService.getAssociations(patientId);
        }
    }

}
