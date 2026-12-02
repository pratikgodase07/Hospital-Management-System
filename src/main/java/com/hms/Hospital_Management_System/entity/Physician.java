
package com.hms.Hospital_Management_System.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Physician")
public class Physician {

    @Id
    @Column(name = "EmployeeID", nullable = false)
    private Integer employeeId;

    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @Column(name = "Position", nullable = false, length = 30)
    private String position;

    @Column(name = "SSN", nullable = false)
    private Integer ssn;

    // Default constructor
    public Physician() {
    }

    // Parameterized constructor
    public Physician(Integer employeeId, String name,
                     String position, Integer ssn) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.ssn = ssn;
    }

    // Getters and Setters
    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Integer getSsn() {
        return ssn;
    }

    public void setSsn(Integer ssn) {
        this.ssn = ssn;
    }
}
