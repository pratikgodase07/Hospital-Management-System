package com.hms.Hospital_Management_System.Service;

import com.hms.Hospital_Management_System.Entity.Nurse;
import com.hms.Hospital_Management_System.Repository.NurseRepository;
import com.hms.Hospital_Management_System.Repository.AppointmentRepository;
import com.hms.Hospital_Management_System.Repository.UndergoesRepository;
import com.hms.Hospital_Management_System.DTO.NurseAssociationsResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class NurseAssociationService {

    private final NurseRepository nurseRepository;
    private final AppointmentRepository appointmentRepository;
    private final UndergoesRepository undergoesRepository;

    public NurseAssociationService(
            NurseRepository nurseRepository,
            AppointmentRepository appointmentRepository,
            UndergoesRepository undergoesRepository) {

        this.nurseRepository = nurseRepository;
        this.appointmentRepository = appointmentRepository;
        this.undergoesRepository = undergoesRepository;
    }

    @Transactional(readOnly = true)
    public Optional<NurseAssociationsResponse> getAssociations(
            Integer nurseId) {

        // Fetch Nurse object
        Optional<Nurse> nurseOptional =
                nurseRepository.findById(nurseId);

        if (nurseOptional.isEmpty()) {
            return Optional.empty();
        }

        Nurse nurse = nurseOptional.get();

        // Fetch associated appointment IDs
        List<String> appointments = appointmentRepository
                .findByPrepNurseOrderByAppointmentIDAsc(nurse)
                .stream()
                .map(appointment ->
                        String.valueOf(appointment.getAppointmentID()))
                .toList();

        // Fetch associated procedure names
        List<String> procedures = undergoesRepository
                .findByAssistingNurseOrderByProcedures_NameAsc(nurse)
                .stream()
                .map(undergoes ->
                        undergoes.getProcedures().getName())
                .toList();

        // Return required information
        return Optional.of(
                new NurseAssociationsResponse(
                        nurse.getName(),
                        nurse.getPosition(),
                        appointments,
                        procedures
                )
        );
    }
}