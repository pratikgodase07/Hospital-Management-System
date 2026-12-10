
package com.hms.Hospital_Management_System.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.Immutable;
import org.springframework.data.domain.Persistable;

@Entity
@Table(name = "Department")
@NoArgsConstructor
@Getter
@Setter
public class Department implements Persistable<Integer> {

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

    // Associated physicians
    @JsonIgnore
    @Setter(AccessLevel.NONE)
    @Immutable
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "Affiliated_With",
            joinColumns = @JoinColumn(name = "Department"),
            inverseJoinColumns = @JoinColumn(name = "Physician")
    )
    private List<Physician> physicians = new ArrayList<>();

    @Transient
    @JsonIgnore
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private boolean isNew = true;

    public Department(Integer departmentId, String name, Integer head) {
        this.departmentId = departmentId;
        this.name = name;
        this.head = head;
    }

    @Override
    @JsonIgnore
    public Integer getId() {
        return departmentId;
    }

    @Override
    @JsonIgnore
    public boolean isNew() {
        return isNew;
    }

    @PostPersist
    @PostLoad
    void markNotNew() {
        this.isNew = false;
    }
}
