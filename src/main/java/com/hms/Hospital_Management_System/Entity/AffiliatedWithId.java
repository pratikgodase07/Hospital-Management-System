package com.hms.Hospital_Management_System.Entity;

import java.io.Serializable;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class AffiliatedWithId implements Serializable {

    private Integer physicianId;
    private Integer departmentId;
}
