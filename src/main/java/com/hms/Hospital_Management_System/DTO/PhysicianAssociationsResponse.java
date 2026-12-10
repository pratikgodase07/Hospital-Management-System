package com.hms.Hospital_Management_System.DTO;

import java.util.List;

public record PhysicianAssociationsResponse(
        String physicianName,
        String position,
        List<String> departments,
        List<String> procedures
) {
}