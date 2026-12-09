
package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Physician;
import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Entity.Procedures;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;
import com.hms.Hospital_Management_System.DTO.PhysicianAssociationsResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PhysicianAssociationService {

    private final PhysicianRepository physicianRepository;

    public PhysicianAssociationService(
            PhysicianRepository physicianRepository) {

        this.physicianRepository = physicianRepository;
    }

    @Transactional(readOnly = true)
    public Optional<PhysicianAssociationsResponse> getAssociations(
            Integer physicianId) {

        return physicianRepository.findById(physicianId)
                .map(physician -> new PhysicianAssociationsResponse(
                        physician.getName(),
                        physician.getPosition(),

                        physician.getDepartments()
                                .stream()
                                .map(Department::getName)
                                .toList(),

                        physician.getTrainedProcedures()
                                .stream()
                                .map(Procedures::getName)
                                .toList()
                ));
    }
}
