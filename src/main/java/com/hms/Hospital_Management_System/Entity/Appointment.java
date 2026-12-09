package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "Appointment")
public class Appointment {

    @Id
    @Column(name = "AppointmentID")
    private Integer appointmentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PrepNurse")
    private Nurse prepNurse;

    public Appointment() {
    }

    public Integer getAppointmentID() {
        return appointmentID;
    }

    public Nurse getPrepNurse() {
        return prepNurse;
    }
}