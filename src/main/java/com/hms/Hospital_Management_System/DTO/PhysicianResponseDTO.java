package com.hms.Hospital_Management_System.DTO;

public class PhysicianResponseDTO {

    private Integer employeeId;
    private String name;
    private String position;
    private String ssnMasked;   // e.g. ***-**-1111 (full SSN is never sent)

    public PhysicianResponseDTO() { }

    // kept so any existing code using the 2-arg constructor still compiles
    public PhysicianResponseDTO(String name, String position) {
        this.name = name;
        this.position = position;
    }

    public PhysicianResponseDTO(Integer employeeId, String name, String position, String ssnMasked) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.ssnMasked = ssnMasked;
    }

    public Integer getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getPosition() { return position; }
    public String getSsnMasked() { return ssnMasked; }
}