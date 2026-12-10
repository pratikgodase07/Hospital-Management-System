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

    // Constructor Injection
    public PhysicianService(
            PhysicianRepository physicianRepository) {

        this.physicianRepository = physicianRepository;
    }

    // Convert Entity into DTO
    private PhysicianResponseDTO convertToDTO(
            Physician physician) {

        return new PhysicianResponseDTO(
                physician.getEmployeeId(),
                physician.getName(),
                physician.getPosition()
        );
    }

    // GET - All Physicians
    public List<PhysicianResponseDTO> getAllPhysicians() {

        return physicianRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // GET - Physician by Employee ID
    public Optional<PhysicianResponseDTO> getPhysicianById(
            Integer id) {

        return physicianRepository.findById(id)
                .map(this::convertToDTO);
    }

    // POST - Add New Physician
    public PhysicianResponseDTO addPhysician(
            Physician physician) {

        // Prevent duplicate Employee ID
        if (physicianRepository.existsById(
                physician.getEmployeeId())) {

            throw new RuntimeException(
                    "Physician ID already exists");
        }

        Physician savedPhysician =
                physicianRepository.save(physician);

        return convertToDTO(savedPhysician);
    }

    // PUT - Update Existing Physician
    public Optional<PhysicianResponseDTO> updatePhysician(
            Integer id, Physician updatedPhysician) {

        return physicianRepository.findById(id)
                .map(existing -> {

                    // Update Name
                    existing.setName(
                            updatedPhysician.getName());

                    // Update Position
                    existing.setPosition(
                            updatedPhysician.getPosition());

                    // Update SSN only when provided.
                    // Otherwise preserve existing SSN.
                    if (updatedPhysician.getSsn() != null) {

                        existing.setSsn(
                                updatedPhysician.getSsn());
                    }

                    // Save Updated Physician
                    Physician savedPhysician =
                            physicianRepository.save(existing);

                    // Return Response DTO
                    return convertToDTO(savedPhysician);
                });
    }
}