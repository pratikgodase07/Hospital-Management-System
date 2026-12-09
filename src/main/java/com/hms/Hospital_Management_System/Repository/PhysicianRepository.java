package com.hms.Hospital_Management_System.Repository;

import com.hms.Hospital_Management_System.Entity.Physician;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhysicianRepository
        extends JpaRepository<Physician, Integer> {

}