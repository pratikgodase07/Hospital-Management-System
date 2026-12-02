package com.hms.Hospital_Management_System.Repository;
import com.hms.Hospital_Management_System.Entity.Procedures;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProceduresRepository
        extends JpaRepository<Procedures, Integer> {

}
