
package com.hms.Hospital_Management_System.Repository;

import com.hms.Hospital_Management_System.Entity.Nurse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NurseRepository extends JpaRepository<Nurse, Integer> {
}
