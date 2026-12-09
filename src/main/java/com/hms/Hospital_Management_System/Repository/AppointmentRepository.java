package com.hms.Hospital_Management_System.Repository;

import com.hms.Hospital_Management_System.Entity.Appointment;
import com.hms.Hospital_Management_System.Entity.Nurse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository
        extends JpaRepository<Appointment, Integer> {

    List<Appointment> findByPrepNurseOrderByAppointmentIDAsc(
            Nurse nurse
    );
}