
package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.DTO.PatientAssociationsResponse;
import com.hms.Hospital_Management_System.Service.PatientAssociationService;

import org.springframework.web.bind.annotation.*;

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
            @PathVariable("patientId") Integer patientId) {
        return associationService.getAssociations(patientId);
    }
}
