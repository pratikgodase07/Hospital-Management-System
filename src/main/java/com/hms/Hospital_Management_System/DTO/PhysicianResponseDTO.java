package com.hms.Hospital_Management_System.DTO;

public class PhysicianResponseDTO {

    private String name;
    private String position;

    public PhysicianResponseDTO() {
    }

    public PhysicianResponseDTO(String name, String position) {
        this.name = name;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }
}