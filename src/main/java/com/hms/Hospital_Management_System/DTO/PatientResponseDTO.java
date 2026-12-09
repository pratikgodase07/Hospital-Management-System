package com.hms.Hospital_Management_System.DTO;

public class PatientResponseDTO {

    private Integer ssn;
    private String name;
    private String address;
    private String phone;
    private Integer insuranceId;
    private Integer pcp;

    public PatientResponseDTO(
            Integer ssn,
            String name,
            String address,
            String phone,
            Integer insuranceId,
            Integer pcp) {

        this.ssn = ssn;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.insuranceId = insuranceId;
        this.pcp = pcp;
    }

    public Integer getSsn() {
        return ssn;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public Integer getInsuranceId() {
        return insuranceId;
    }

    public Integer getPcp() {
        return pcp;
    }
}