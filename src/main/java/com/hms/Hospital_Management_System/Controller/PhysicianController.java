
package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.Service.PhysicianService;
import com.hms.Hospital_Management_System.Service.PhysicianAssociationService;

import com.hms.Hospital_Management_System.Entity.Physician;

import com.hms.Hospital_Management_System.DTO.PhysicianResponseDTO;
import com.hms.Hospital_Management_System.DTO.PhysicianAssociationsResponse;

import com.hms.Hospital_Management_System.Exception.ResourceNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/physicians")
public class PhysicianController {

    private final PhysicianService physicianService;
    private final PhysicianAssociationService physicianAssociationService;

    public PhysicianController(
            PhysicianService physicianService,
            PhysicianAssociationService physicianAssociationService) {

        this.physicianService = physicianService;
        this.physicianAssociationService = physicianAssociationService;
    }

    // GET - All physicians
    @GetMapping
    public ResponseEntity<List<PhysicianResponseDTO>> getAllPhysicians() {

        return ResponseEntity.ok(
                physicianService.getAllPhysicians());
    }

    // GET - Physician by EmployeeID
    @GetMapping("/{id}")
    public ResponseEntity<PhysicianResponseDTO> getPhysicianById(
            @PathVariable Integer id) {

        PhysicianResponseDTO physician = physicianService
                .getPhysicianById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Physician not found with EmployeeID: " + id
                        ));

        return ResponseEntity.ok(physician);
    }

    // POST - Add physician
    @PostMapping
    public ResponseEntity<PhysicianResponseDTO> addPhysician(
            @RequestBody Physician physician) {

        PhysicianResponseDTO savedPhysician =
                physicianService.addPhysician(physician);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedPhysician);
    }

    // PUT - Update physician
    @PutMapping("/{id}")
    public ResponseEntity<PhysicianResponseDTO> updatePhysician(
            @PathVariable Integer id,
            @RequestBody Physician physician) {

        PhysicianResponseDTO updatedPhysician = physicianService
                .updatePhysician(id, physician)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Physician not found with EmployeeID: " + id
                        ));

        return ResponseEntity.ok(updatedPhysician);
    }


    // GET - Physician associations
    @GetMapping("/{id}/associations")
    public ResponseEntity<PhysicianAssociationsResponse> getAssociations(
            @PathVariable Integer id) {

        PhysicianAssociationsResponse response =
                physicianAssociationService.getAssociations(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Physician not found with EmployeeID: " + id
                                ));

        return ResponseEntity.ok(response);
    }

}
