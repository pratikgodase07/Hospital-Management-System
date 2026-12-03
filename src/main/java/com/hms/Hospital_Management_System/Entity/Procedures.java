package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "Procedures")

public class Procedures {

    @Id
    @Column(name = "Code", nullable = false)

    private Integer code;

    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @Column(name = "Cost", nullable = false)
    private Float cost;

}
