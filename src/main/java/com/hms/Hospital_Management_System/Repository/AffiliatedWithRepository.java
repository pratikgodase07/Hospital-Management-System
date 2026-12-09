package com.hms.Hospital_Management_System.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.Hospital_Management_System.Entity.AffiliatedWith;
import com.hms.Hospital_Management_System.Entity.AffiliatedWithId;

public interface AffiliatedWithRepository
        extends JpaRepository<AffiliatedWith, AffiliatedWithId> {

    List<AffiliatedWith>
    findByDepartmentIdOrderByPrimaryAffiliationDescPhysician_NameAsc(
            Integer departmentId);
}