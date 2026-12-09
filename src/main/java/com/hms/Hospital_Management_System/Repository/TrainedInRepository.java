package com.hms.Hospital_Management_System.Repository;

import com.hms.Hospital_Management_System.Entity.TrainedIn;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainedInRepository extends JpaRepository<TrainedIn, TrainedIn.TrainedInId> {

    public List<TrainedIn> findByTreatment_NameIgnoreCase(String name);

    List<TrainedIn> findByTreatment_Code(Integer code);
}
