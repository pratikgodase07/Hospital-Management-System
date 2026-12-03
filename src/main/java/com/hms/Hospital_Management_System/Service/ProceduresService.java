package com.hms.Hospital_Management_System.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.Hospital_Management_System.DTO.ProceduresDTO;
//import com.hms.Hospital_Management_System.Entity.Procedures;
import com.hms.Hospital_Management_System.Repository.ProceduresRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor 

public class ProceduresService {

    private final ProceduresRepository repository;

    

    /*public List<Procedures> getAllProcedures() {
        return repository.findAll();
    }*/
     public List<ProceduresDTO> getAllProcedures() {
        return repository.findAll()
                .stream()
                .map(p -> new ProceduresDTO(
                        p.getName(),
                        p.getCost()
                ))
                .toList();
    }
}
