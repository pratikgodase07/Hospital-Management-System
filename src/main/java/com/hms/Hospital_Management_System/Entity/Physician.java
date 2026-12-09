
package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Physician")
public class Physician {

    @Id
    @Positive(message = "Employee ID must be positive")
    @Column(name = "EmployeeID", nullable = false)
    private Integer employeeId;

    @NotBlank(message = "Physician name is required")
    @Size(max = 30, message = "Name cannot exceed 30 characters")
    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @NotBlank(message = "Position is required")
    @Size(max = 30, message = "Position cannot exceed 30 characters")
    @Column(name = "Position", nullable = false, length = 30)
    private String position;

    @NotNull(message = "SSN is required")
    @Positive(message = "SSN must be positive")
    @Column(name = "SSN", nullable = false)
    private Integer ssn;

    // Physician's affiliated departments
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "Affiliated_With",
            joinColumns = @JoinColumn(
                    name = "Physician",
                    referencedColumnName = "EmployeeID"
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "Department",
                    referencedColumnName = "DepartmentID"
            )
    )
    private List<Department> departments = new ArrayList<>();

    // Procedures for which the physician is trained
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "Trained_In",
            joinColumns = @JoinColumn(
                    name = "Physician",
                    referencedColumnName = "EmployeeID"
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "Treatment",
                    referencedColumnName = "Code"
            )
    )
    private List<Procedures> trainedProcedures = new ArrayList<>();

    public Physician() {
    }

    public Physician(Integer employeeId, String name,
                     String position, Integer ssn) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.ssn = ssn;
    }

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

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Procedures> getTrainedProcedures() {
        return trainedProcedures;
    }

    public void setTrainedProcedures(List<Procedures> trainedProcedures) {
        this.trainedProcedures = trainedProcedures;
    }
}
