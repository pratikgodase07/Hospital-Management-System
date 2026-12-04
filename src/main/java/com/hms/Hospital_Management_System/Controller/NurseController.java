
package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.Entity.Nurse;
import com.hms.Hospital_Management_System.DTO.NurseResponseDTO;
import com.hms.Hospital_Management_System.Service.NurseService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nurses")
public class NurseController {

    private final NurseService nurseService;

    public NurseController(NurseService nurseService) {
        this.nurseService = nurseService;
    }

    // POST - Add Nurse
    @PostMapping
    public ResponseEntity<Nurse> addNurse(@RequestBody Nurse nurse) {
        Nurse savedNurse = nurseService.addNurse(nurse);
        return new ResponseEntity<>(savedNurse, HttpStatus.CREATED);
    }

    // GET - Get All Nurses (Hide Employee ID and SSN)
    @GetMapping
    public ResponseEntity<List<NurseResponseDTO>> getAllNurses() {
        return ResponseEntity.ok(nurseService.getAllNurses());
    }

    // GET - Get Nurse By ID
    @GetMapping("/{id}")
    public ResponseEntity<Nurse> getNurseById(@PathVariable Integer id) {
        return ResponseEntity.ok(nurseService.getNurseById(id));
    }

    // PUT - Update Nurse
    @PutMapping("/{id}")
    public ResponseEntity<Nurse> updateNurse(
            @PathVariable Integer id,
            @RequestBody Nurse nurse) {

        return ResponseEntity.ok(nurseService.updateNurse(id, nurse));
    }
}
