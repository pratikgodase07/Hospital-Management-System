package com.hms.Hospital_Management_System.Controller;
import com.hms.Hospital_Management_System.DTO.PhysicianResponseDTO;
import com.hms.Hospital_Management_System.DTO.ProceduresDTO;
import com.hms.Hospital_Management_System.Entity.Procedures;

import com.hms.Hospital_Management_System.Service.ProceduresService;

import lombok.AllArgsConstructor;

import java.util.List;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/procedures")

@AllArgsConstructor
public class ProceduresController {

    private final ProceduresService service;




    /*  @GetMapping
     public List<Procedures> getAllProcedures() {
         return service.getAllProcedures();
     }*/
    @GetMapping
    public List<ProceduresDTO> getAllProcedures() {
        return service.getAllProcedures();
    }
    @GetMapping("/search")
    public List<Procedures> searchProcedures(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Float cost) {

        return service.searchProcedures(name, cost);
    }

    @GetMapping("/{code}")
    public Procedures getProcedureById(@PathVariable Integer code) {
        return service.getProcedureById(code);
    }
    @PostMapping
    public Procedures addProcedure(@RequestBody Procedures procedure) {
        return service.addProcedure(procedure);
    }
    @PutMapping("/{code}")
    public Procedures updateProcedure(
            @PathVariable Integer code,
            @RequestBody Procedures procedure) {
        return service.updateProcedure(code, procedure);
    }

    @GetMapping("/{code}/physicians")
    public List<PhysicianResponseDTO> getPhysiciansByProcedure(
            @PathVariable Integer code) {

        return service.getPhysiciansByProcedure(code);
    }

}