
package com.hms.Hospital_Management_System.DTO;

public class PhysicianResponseDTO {

    private Integer employeeId;
    private String name;
    private String position;
    private Integer ssn;

    public PhysicianResponseDTO() {
    }

    // Constructor used by association responses
    public PhysicianResponseDTO(String name, String position) {
        this.name = name;
        this.position = position;
    }

    public PhysicianResponseDTO(
            Integer employeeId,
            String name,
            String position,
            Integer ssn) {

        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.ssn = ssn;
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

    public Integer getSsn() {
        return ssn;
    }
}
