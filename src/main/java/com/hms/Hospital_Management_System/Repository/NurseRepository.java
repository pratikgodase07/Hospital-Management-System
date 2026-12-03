package com.hms.Hospital_Management_System.repository;

import com.hms.Hospital_Management_System.entity.Nurse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NurseRepository extends JpaRepository<Nurse, Integer> {

}