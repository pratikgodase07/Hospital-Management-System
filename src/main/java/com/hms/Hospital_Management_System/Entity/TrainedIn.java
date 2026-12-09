package com.hms.Hospital_Management_System.Entity;



import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "Trained_In")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@IdClass(TrainedIn.TrainedInId.class)
public class TrainedIn {

    @Id
    @ManyToOne
    @JoinColumn(name = "Physician")
    private Physician physician;

    @Id
    @ManyToOne
    @JoinColumn(name = "Treatment")
    private Procedures treatment;

    @Column(name = "CertificationDate")
    private LocalDateTime certificationDate;

    @Column(name = "CertificationExpires")
    private LocalDateTime certificationExpires;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TrainedInId implements Serializable {

        private Integer physician;
        private Integer treatment;
    }
}