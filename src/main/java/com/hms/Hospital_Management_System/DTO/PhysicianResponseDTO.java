package com.hms.Hospital_Management_System.DTO;

public class PhysicianResponseDTO {

    private Integer employeeId;
    private String name;
    private String position;

    public PhysicianResponseDTO() {
    }

    public PhysicianResponseDTO(
            Integer employeeId,
            String name,
            String position) {

        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }
}