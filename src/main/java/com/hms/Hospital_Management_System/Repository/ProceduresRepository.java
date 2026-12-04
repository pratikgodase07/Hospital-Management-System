package com.hms.Hospital_Management_System.Repository;
import com.hms.Hospital_Management_System.Entity.Procedures;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProceduresRepository
        extends JpaRepository<Procedures, Integer> {

    List<Procedures> findByNameContainingIgnoreCaseAndCost(String name, Float cost);

    List<Procedures> findByNameContainingIgnoreCase(String name);

    List<Procedures> findByCost(Float cost);
    boolean existsByName(String name);
    boolean existsById(Integer code);

}
