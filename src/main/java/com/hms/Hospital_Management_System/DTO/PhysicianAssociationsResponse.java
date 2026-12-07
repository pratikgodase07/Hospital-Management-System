
package com.hms.Hospital_Management_System.DTO;

import java.util.List;

public class PhysicianAssociationsResponse {

    private String physicianName;
    private String position;
    private List<String> departments;
    private List<String> procedures;

    public PhysicianAssociationsResponse(
            String physicianName,
            String position,
            List<String> departments,
            List<String> procedures) {

        this.physicianName = physicianName;
        this.position = position;
        this.departments = departments;
        this.procedures = procedures;
    }

    public String getPhysicianName() {
        return physicianName;
    }

    public String getPosition() {
        return position;
    }

    public List<String> getDepartments() {
        return departments;
    }

    public List<String> getProcedures() {
        return procedures;
    }
}
