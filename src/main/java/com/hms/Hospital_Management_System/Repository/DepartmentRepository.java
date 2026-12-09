package com.hms.Hospital_Management_System.Repository;

import com.hms.Hospital_Management_System.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
        extends JpaRepository<Department, Integer> {

    boolean existsByName(String name);

    boolean existsByNameAndDepartmentIdNot(
            String name, Integer departmentId);
}