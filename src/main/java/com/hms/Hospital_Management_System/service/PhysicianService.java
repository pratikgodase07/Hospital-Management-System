
package com.hms.Hospital_Management_System.service;

import com.hms.Hospital_Management_System.entity.Physician;
import com.hms.Hospital_Management_System.repository.PhysicianRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PhysicianService {

    private final PhysicianRepository physicianRepository;

    // Constructor injection
    public PhysicianService(PhysicianRepository physicianRepository) {
        this.physicianRepository = physicianRepository;
    }

    // Get all physicians
    public List<Physician> getAllPhysicians() {
        return physicianRepository.findAll();
    }

    // Get physician by EmployeeID
    public Physician getPhysicianById(Integer id) {
        return physicianRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Physician not found: " + id));
    }

    // Add new physician
    public Physician addPhysician(Physician physician) {

        if (physicianRepository.existsById(physician.getEmployeeId())) {
            throw new RuntimeException("Physician ID already exists");
        }

        return physicianRepository.save(physician);
    }

    // Update existing physician
    public Physician updatePhysician(
            Integer id, Physician updatedPhysician) {

        Physician existing = getPhysicianById(id);

        existing.setName(updatedPhysician.getName());
        existing.setPosition(updatedPhysician.getPosition());
        existing.setSsn(updatedPhysician.getSsn());

        return physicianRepository.save(existing);
    }

    // Delete physician
    public void deletePhysician(Integer id) {

        Physician existing = getPhysicianById(id);

        physicianRepository.delete(existing);
    }
}
