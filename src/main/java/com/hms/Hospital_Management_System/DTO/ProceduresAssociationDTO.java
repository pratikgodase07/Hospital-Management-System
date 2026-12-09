
package com.hms.Hospital_Management_System.DTO;

public class ProceduresAssociationDTO {

    private String name;
    private String position;

    public ProceduresAssociationDTO() {
    }

    public ProceduresAssociationDTO(String name, String position) {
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
