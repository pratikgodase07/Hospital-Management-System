package com.hms.Hospital_Management_System.DTO;

import java.util.List;

public class NurseAssociationsResponse {

    private String nurseName;
    private String position;
    private List<String> appointments;
    private List<String> procedures;

    public NurseAssociationsResponse(
            String nurseName,
            String position,
            List<String> appointments,
            List<String> procedures) {

        this.nurseName = nurseName;
        this.position = position;
        this.appointments = appointments;
        this.procedures = procedures;
    }

    public String getNurseName() {
        return nurseName;
    }

    public String getPosition() {
        return position;
    }

    public List<String> getAppointments() {
        return appointments;
    }

    public List<String> getProcedures() {
        return procedures;
    }
}