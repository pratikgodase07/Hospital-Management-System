
package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Patient")
public class Patient {

    @Id
    @Column(name = "SSN", nullable = false)
    private Integer ssn;

    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @Column(name = "Address", nullable = false, length = 30)
    private String address;

    @Column(name = "Phone", nullable = false, length = 30)
    private String phone;

    @Column(name = "InsuranceID", nullable = false)
    private Integer insuranceId;

    @Column(name = "PCP", nullable = false)
    private Integer pcp;

    public Patient() {}

    public Integer getSsn() {
        return ssn;
    }

    public void setSsn(Integer ssn) {
        this.ssn = ssn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getInsuranceId() {
        return insuranceId;
    }

    public void setInsuranceId(Integer insuranceId) {
        this.insuranceId = insuranceId;
    }

    public Integer getPcp() {
        return pcp;
    }

    public void setPcp(Integer pcp) {
        this.pcp = pcp;
    }
}
