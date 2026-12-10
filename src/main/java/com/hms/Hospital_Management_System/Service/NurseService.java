package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Nurse;
import com.hms.Hospital_Management_System.DTO.NurseResponseDTO;
import com.hms.Hospital_Management_System.Repository.NurseRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NurseService {

    private final NurseRepository nurseRepository;

    public NurseService(NurseRepository nurseRepository) {
        this.nurseRepository = nurseRepository;
    }

    // Convert Nurse Entity into DTO
    private NurseResponseDTO convertToDTO(Nurse nurse) {

        return new NurseResponseDTO(
                nurse.getEmployeeID(),
                nurse.getName(),
                nurse.getPosition(),
                nurse.getRegistered()
        );
    }

    // POST - Add Nurse
    public Nurse addNurse(Nurse nurse) {

        if (nurseRepository.existsById(nurse.getEmployeeID())) {

            throw new RuntimeException("Nurse already exists");
        }

        return nurseRepository.save(nurse);
    }

    // GET - Get All Nurses
    public List<NurseResponseDTO> getAllNurses() {

        return nurseRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // GET - Get Nurse By ID
    public NurseResponseDTO getNurseById(Integer id) {

        Nurse nurse = nurseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Nurse not found with ID: " + id));

        return convertToDTO(nurse);
    }

    // PUT - Update Nurse
    public Nurse updateNurse(Integer id, Nurse updatedNurse) {

        Nurse existingNurse = nurseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Nurse not found with ID: " + id));

        existingNurse.setName(updatedNurse.getName());

        existingNurse.setPosition(updatedNurse.getPosition());

        existingNurse.setRegistered(updatedNurse.getRegistered());

        // Preserve existing SSN when updating without SSN
        if (updatedNurse.getSsn() != null) {

            existingNurse.setSsn(updatedNurse.getSsn());
        }

        return nurseRepository.save(existingNurse);
    }
}