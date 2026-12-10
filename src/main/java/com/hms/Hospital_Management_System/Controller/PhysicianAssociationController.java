package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.DTO.PhysicianAssociationsResponse;
import com.hms.Hospital_Management_System.Service.PhysicianAssociationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/physicians")
public class PhysicianAssociationController {

    private final PhysicianAssociationService associationService;

    public PhysicianAssociationController(
            PhysicianAssociationService associationService) {

        this.associationService = associationService;
    }

    @GetMapping("/{id}/associations")
    public ResponseEntity<PhysicianAssociationsResponse>
            getAssociations(@PathVariable("id") Integer id) {

        return ResponseEntity.ok(
                associationService.getAssociations(id)
        );
    }
}