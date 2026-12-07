
package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Department")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Department {

    @Id
    @Positive(message = "Department ID must be positive")
    @Column(name = "DepartmentID", nullable = false)
    private Integer departmentId;

    @NotBlank(message = "Department name is required")
    @Size(max = 30, message = "Name cannot exceed 30 characters")
    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @NotNull(message = "Department head is required")
    @Positive(message = "Head ID must be positive")
    @Column(name = "Head", nullable = false)
    private Integer head;

}

