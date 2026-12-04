package com.hms.Hospital_Management_System.DTO;

public class NurseResponseDTO {

    private String name;
    private String position;
    private Boolean registered;

    public NurseResponseDTO(String name, String position, Boolean registered) {
        this.name = name;
        this.position = position;
        this.registered = registered;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public Boolean getRegistered() {
        return registered;
    }
}