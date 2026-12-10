package com.hms.Hospital_Management_System.DTO;

import java.util.List;

public record NurseAssociationsResponse(

        String nurseName,

        String position,

        List<String> patients,

        List<String> appointments,

        List<String> onCalls,

        List<String> procedures

) {
}