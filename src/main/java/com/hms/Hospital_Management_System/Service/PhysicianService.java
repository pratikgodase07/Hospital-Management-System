
package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Physician;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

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
    public Optional<Physician> getPhysicianById(Integer id) {
        return physicianRepository.findById(id);
    }

    // Add new physician
    public Physician addPhysician(Physician physician) {

        if (physicianRepository.existsById(physician.getEmployeeId())) {
            throw new RuntimeException("Physician ID already exists");
        }

        return physicianRepository.save(physician);
    }

    // Update existing physician
    public Optional<Physician> updatePhysician(
            Integer id, Physician updatedPhysician) {

        return physicianRepository.findById(id).map(existing -> {
            existing.setName(updatedPhysician.getName());
            existing.setPosition(updatedPhysician.getPosition());
            existing.setSsn(updatedPhysician.getSsn());
            return physicianRepository.save(existing);
        });
    }

    // Delete physician
    public void deletePhysician(Integer id) {

        physicianRepository.findById(id).ifPresent(physicianRepository::delete);
    }
}
