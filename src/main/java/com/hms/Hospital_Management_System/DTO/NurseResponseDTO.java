package com.hms.Hospital_Management_System.DTO;

public class NurseResponseDTO {

    private Integer employeeId;
    private String name;
    private String position;
    private Boolean registered;

    public NurseResponseDTO(
            Integer employeeId,
            String name,
            String position,
            Boolean registered) {

        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.registered = registered;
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

    public Boolean getRegistered() {
        return registered;
    }
}