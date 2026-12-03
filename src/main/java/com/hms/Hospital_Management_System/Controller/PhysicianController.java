
package com.hms.Hospital_Management_System.Controller;

import com.hms.Hospital_Management_System.Service.PhysicianService;
import com.hms.Hospital_Management_System.Entity.Physician;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/physicians")
public class PhysicianController {

    private final PhysicianService physicianService;

    public PhysicianController(PhysicianService physicianService) {
        this.physicianService = physicianService;
    }

    // GET - All physicians
    @GetMapping
    public ResponseEntity<List<Physician>> getAllPhysicians() {

        return ResponseEntity.ok(
                physicianService.getAllPhysicians());
    }

    // GET - Physician by EmployeeID
    @GetMapping("/{id}")
    public ResponseEntity<Physician> getPhysicianById(
            @PathVariable Integer id) {

        return physicianService.getPhysicianById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST - Add physician
    @PostMapping
    public ResponseEntity<Physician> addPhysician(
            @RequestBody Physician physician) {

        Physician savedPhysician =
                physicianService.addPhysician(physician);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedPhysician);
    }

    // PUT - Update physician
    @PutMapping("/{id}")
    public ResponseEntity<Physician> updatePhysician(
            @PathVariable Integer id,
            @RequestBody Physician physician) {

        return physicianService.updatePhysician(id, physician)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
