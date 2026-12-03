package com.hms.Hospital_Management_System.Repository;
import com.hms.Hospital_Management_System.Entity.Procedures;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProceduresRepository
        extends JpaRepository<Procedures, Integer> {

                Page<Procedures> findByNameContainingIgnoreCaseAndCost(String name, Float cost, Pageable pageable);

    Page<Procedures> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Procedures> findByCost(Float cost, Pageable pageable);
    boolean existsByName(String name);
    boolean existsById(Integer code);

}
