package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Physician")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Physician {

    @Id
    @Column(name = "EmployeeID")
    private Integer employeeId;

    @Column(name = "Name")
    private String name;

    @Column(name = "Position")
    private String position;

    @Column(name = "SSN")
    private Integer ssn;
}