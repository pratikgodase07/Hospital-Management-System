
package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Procedures")
public class Procedures {

    @Id
    @Column(name = "Code", nullable = false)
    private Integer code;

    @Column(name = "Name", nullable = false, length = 30)
    private String name;

    @Column(name = "Cost", nullable = false)
    private Float cost;

    // Default constructor
    public Procedures() {
    }

    // Parameterized constructor
    public Procedures(Integer code, String name, Float cost) {
        this.code = code;
        this.name = name;
        this.cost = cost;
    }

    // Getters and Setters
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Float getCost() {
        return cost;
    }

    public void setCost(Float cost) {
        this.cost = cost;
    }
}
