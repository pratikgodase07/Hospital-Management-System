package com.hms.Hospital_Management_System.service;

import com.hms_backend.entity.Nurse;
import com.hms_backend.repository.NurseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NurseService {

    private final NurseRepository nurseRepository;

    public NurseService(NurseRepository nurseRepository) {
        this.nurseRepository = nurseRepository;
    }

    // Add or update nurse
    public Nurse saveNurse(Nurse nurse) {
        return nurseRepository.save(nurse);
    }

    // Get all nurses
    public List<Nurse> getAllNurses() {
        return nurseRepository.findAll();
    }

    // Get nurse by ID
    public Optional<Nurse> getNurseById(Integer id) {
        return nurseRepository.findById(id);
    }

    // Update nurse
    public Nurse updateNurse(Integer id, Nurse nurse) {

        Nurse existingNurse = nurseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Nurse not found"));

        existingNurse.setName(nurse.getName());
        existingNurse.setPosition(nurse.getPosition());
        existingNurse.setRegistered(nurse.getRegistered());
        existingNurse.setSsn(nurse.getSsn());

        return nurseRepository.save(existingNurse);
    }

    // Delete nurse
    public void deleteNurse(Integer id) {
        nurseRepository.deleteById(id);
    }
}
