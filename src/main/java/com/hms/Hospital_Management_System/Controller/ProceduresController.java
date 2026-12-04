package com.hms.Hospital_Management_System.Controller;
import com.hms.Hospital_Management_System.DTO.ProceduresDTO;
import com.hms.Hospital_Management_System.Entity.Procedures;

import com.hms.Hospital_Management_System.Service.ProceduresService;

import lombok.AllArgsConstructor;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    
}