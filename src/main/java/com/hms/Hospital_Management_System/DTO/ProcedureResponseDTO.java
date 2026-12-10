package com.hms.Hospital_Management_System.DTO;

public class ProcedureResponseDTO {

    private Integer code;
    private String name;
    private Double cost;

    public ProcedureResponseDTO(
            Integer code,
            String name,
            Double cost) {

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

    public Double getCost() {
        return cost;
    }
}