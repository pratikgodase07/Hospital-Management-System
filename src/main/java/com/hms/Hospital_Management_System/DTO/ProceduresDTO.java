package com.hms.Hospital_Management_System.DTO;

public class ProceduresDTO {

    private Integer code;
    private String name;
    private Float cost;

    public ProceduresDTO(Integer code, String name, Float cost) {
        this.code = code;
        this.name = name;
        this.cost = cost;
    }

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Float getCost() {
        return cost;
    }
}