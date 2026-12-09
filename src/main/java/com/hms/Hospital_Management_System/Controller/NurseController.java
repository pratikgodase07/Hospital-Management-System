package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.Entity.Nurse;
import com.hms.Hospital_Management_System.DTO.NurseResponseDTO;
import com.hms.Hospital_Management_System.DTO.NurseAssociationsResponse;
import com.hms.Hospital_Management_System.Service.NurseService;
import com.hms.Hospital_Management_System.Service.NurseAssociationService;
import com.hms.Hospital_Management_System.Exception.ResourceNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nurses")
public class NurseController {

    private final NurseService nurseService;
    private final NurseAssociationService nurseAssociationService;

    public NurseController(
            NurseService nurseService,
            NurseAssociationService nurseAssociationService) {

        this.nurseService = nurseService;
        this.nurseAssociationService = nurseAssociationService;
    }

    // POST - Add Nurse
    @PostMapping
    public ResponseEntity<Nurse> addNurse(@RequestBody Nurse nurse) {

        Nurse savedNurse = nurseService.addNurse(nurse);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedNurse);
    }

    // GET - Get All Nurses
    @GetMapping
    public ResponseEntity<List<NurseResponseDTO>> getAllNurses() {

        return ResponseEntity.ok(nurseService.getAllNurses());
    }

    // GET - Get Nurse By ID
    @GetMapping("/{id}")
    public ResponseEntity<Nurse> getNurseById(
            @PathVariable("id") Integer id) {

        return ResponseEntity.ok(nurseService.getNurseById(id));
    }

    // PUT - Update Nurse
    @PutMapping("/{id}")
    public ResponseEntity<Nurse> updateNurse(
            @PathVariable("id") Integer id,
            @RequestBody Nurse nurse) {

        return ResponseEntity.ok(
                nurseService.updateNurse(id, nurse));
    }

    // GET - Nurse Associations
    @GetMapping("/{id}/associations")
    public ResponseEntity<NurseAssociationsResponse> getNurseAssociations(
            @PathVariable("id") Integer id) {

        NurseAssociationsResponse response =
                nurseAssociationService.getAssociations(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Nurse not found with ID: " + id));

        return ResponseEntity.ok(response);
    }
}