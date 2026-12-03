package com.hms.Hospital_Management_System.Controller;
import com.hms.Hospital_Management_System.DTO.ProceduresDTO;
//import com.hms.Hospital_Management_System.Entity.Procedures;
import com.hms.Hospital_Management_System.Service.ProceduresService;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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

    
}