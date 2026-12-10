package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.DTO.NurseAssociationsResponse;
import com.hms.Hospital_Management_System.Service.NurseAssociationService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nurses")
public class NurseAssociationController {

    private final NurseAssociationService associationService;

    public NurseAssociationController(
            NurseAssociationService associationService) {

        this.associationService = associationService;
    }

    @GetMapping("/{id}/associations")
    public NurseAssociationsResponse getAssociations(
            @PathVariable("id") Integer id) {

        return associationService.getAssociations(id);
    }
}