
package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "Department")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Department {

    @Id
    @Column(name = "DepartmentID", nullable = false)
    private Integer departmentId;

    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @Column(name = "Head", nullable = false)
    private Integer head;

    // Department physician association
    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "Affiliated_With",
            joinColumns = @JoinColumn(name = "Department"),
            inverseJoinColumns = @JoinColumn(name = "Physician")
    )
    private List<Physician> physicians = new ArrayList<>();

}

