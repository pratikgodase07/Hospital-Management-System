package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
public class UndergoesId implements Serializable {

    @Column(name = "Patient")
    private Integer patient;

    @Column(name = "Procedures")
    private Integer procedures;

    @Column(name = "Stay")
    private Integer stay;

    @Column(name = "DateUndergoes")
    private LocalDateTime dateUndergoes;

    public UndergoesId() {
    }

    public UndergoesId(Integer patient,
                       Integer procedures,
                       Integer stay,
                       LocalDateTime dateUndergoes) {

        this.patient = patient;
        this.procedures = procedures;
        this.stay = stay;
        this.dateUndergoes = dateUndergoes;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof UndergoesId other)) {
            return false;
        }

        return Objects.equals(patient, other.patient)
                && Objects.equals(procedures, other.procedures)
                && Objects.equals(stay, other.stay)
                && Objects.equals(dateUndergoes, other.dateUndergoes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                patient, procedures, stay, dateUndergoes
        );
    }
}