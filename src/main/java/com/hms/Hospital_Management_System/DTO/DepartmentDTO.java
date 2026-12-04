package com.hms.Hospital_Management_System.DTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;

@AllArgsConstructor 
public class DepartmentDTO {
    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @Column(name = "Head", nullable = false)
    private Integer head;

}
