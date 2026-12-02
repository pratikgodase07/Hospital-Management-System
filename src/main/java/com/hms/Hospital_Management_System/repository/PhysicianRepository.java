
package com.hms.Hospital_Management_System.repository;

import com.hms.Hospital_Management_System.entity.Physician;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhysicianRepository
        extends JpaRepository<Physician, Integer> {

}
