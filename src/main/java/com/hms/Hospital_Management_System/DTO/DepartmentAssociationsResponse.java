package com.hms.Hospital_Management_System.DTO;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class DepartmentAssociationsResponse {

    private String departmentName;
    private PhysicianInfo departmentHead;
    private List<PhysicianInfo> physicians;

    @AllArgsConstructor
    @Getter
    @Setter
    public static class PhysicianInfo {

        private String name;
        private String position;

    }
}

