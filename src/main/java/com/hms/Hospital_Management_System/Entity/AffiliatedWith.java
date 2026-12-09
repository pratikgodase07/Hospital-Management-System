package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Affiliated_With")
@IdClass(AffiliatedWithId.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AffiliatedWith {

    @Id
    @Column(name = "Physician")
    private Integer physicianId;

    @Id
    @Column(name = "Department")
    private Integer departmentId;

    @Column(name = "PrimaryAffiliation")
    private boolean primaryAffiliation;

    @ManyToOne
    @JoinColumn(
            name = "Physician",
            insertable = false,
            updatable = false
    )
    private Physician physician;
}