package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "Undergoes")
public class Undergoes {

    @EmbeddedId
    private UndergoesId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AssistingNurse")
    private Nurse assistingNurse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "Procedures",
            referencedColumnName = "Code",
            insertable = false,
            updatable = false
    )
    private Procedures procedures;

    public Undergoes() {
    }

    public UndergoesId getId() {
        return id;
    }

    public Nurse getAssistingNurse() {
        return assistingNurse;
    }

    public Procedures getProcedures() {
        return procedures;
    }
}