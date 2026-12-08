package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Physician;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;
import com.hms.Hospital_Management_System.DTO.PhysicianResponseDTO;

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

    // Convert Entity into DTO (SSN is masked, the full SSN is never sent out)
    private PhysicianResponseDTO convertToDTO(Physician physician) {
        return new PhysicianResponseDTO(
                physician.getEmployeeId(),
                physician.getName(),
                physician.getPosition(),
                maskSsn(physician.getSsn())
        );
    }

    // 111111111 -> ***-**-1111
    private String maskSsn(Integer ssn) {
        if (ssn == null) return "***-**-****";
        String digits = String.format("%09d", ssn);
        return "***-**-" + digits.substring(5);
    }

    // Get all physicians
    public List<PhysicianResponseDTO> getAllPhysicians() {
        return physicianRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get physician by EmployeeID
    public Optional<PhysicianResponseDTO> getPhysicianById(Integer id) {
        return physicianRepository.findById(id)
                .map(this::convertToDTO);
    }

    // Add new physician
    public PhysicianResponseDTO addPhysician(Physician physician) {

        if (physicianRepository.existsById(physician.getEmployeeId())) {
            throw new RuntimeException("Physician ID already exists");
        }

        Physician savedPhysician = physicianRepository.save(physician);

        return convertToDTO(savedPhysician);
    }

    // Update existing physician (SSN changes only when a new one is sent)
    public Optional<PhysicianResponseDTO> updatePhysician(
            Integer id, Physician updatedPhysician) {

        return physicianRepository.findById(id).map(existing -> {
            existing.setName(updatedPhysician.getName());
            existing.setPosition(updatedPhysician.getPosition());

            if (updatedPhysician.getSsn() != null) {
                existing.setSsn(updatedPhysician.getSsn());
            }

            Physician savedPhysician = physicianRepository.save(existing);

            return convertToDTO(savedPhysician);
        });
    }
}