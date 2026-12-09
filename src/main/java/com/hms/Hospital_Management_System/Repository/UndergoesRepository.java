package com.hms.Hospital_Management_System.Repository;

import com.hms.Hospital_Management_System.Entity.Undergoes;
import com.hms.Hospital_Management_System.Entity.UndergoesId;
import com.hms.Hospital_Management_System.Entity.Nurse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UndergoesRepository
        extends JpaRepository<Undergoes, UndergoesId> {

    List<Undergoes> findByAssistingNurseOrderByProcedures_NameAsc(
            Nurse nurse
    );
}