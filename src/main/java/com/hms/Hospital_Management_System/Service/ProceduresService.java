package com.hms.Hospital_Management_System.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hms.Hospital_Management_System.DTO.ProceduresDTO;
import com.hms.Hospital_Management_System.Entity.Procedures;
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

    public Page<Procedures> searchProcedures(String name, Float cost, Pageable pageable) {
    if (name != null && cost != null) {
        return repository.findByNameContainingIgnoreCaseAndCost(name, cost, pageable);
    } else if (name != null) {
        return repository.findByNameContainingIgnoreCase(name, pageable);
    } else if (cost != null) {
        return repository.findByCost(cost, pageable);
    }
    return repository.findAll(pageable);
}

public Procedures getProcedureById(Integer code) {
        return repository.findById(code)
                .orElseThrow(() ->
                        new RuntimeException("Procedure not found"));
    }
    public Procedures addProcedure(Procedures procedure) {
        if (repository.existsByName(procedure.getName())||repository.existsById(procedure.getCode())) {
            throw new RuntimeException("Procedure already exists");
        }
        return repository.save(procedure);
    }
    
    

    public Procedures updateProcedure(Integer code, Procedures updated) {
        Procedures existing = repository.findById(code)
            .orElseThrow(() -> new RuntimeException("Procedure not found with code " + code));

        existing.setName(updated.getName());
        existing.setCost(updated.getCost());

        return repository.save(existing);
    }


}
