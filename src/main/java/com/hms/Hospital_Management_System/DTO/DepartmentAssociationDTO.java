package com.hms.Hospital_Management_System.DTO;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class DepartmentAssociationDTO {

    private Integer departmentId;
    private String departmentName;
    private List<String> physicianNames;

}
