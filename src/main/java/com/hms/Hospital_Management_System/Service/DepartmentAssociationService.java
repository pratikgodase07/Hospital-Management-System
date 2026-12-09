
/*package com.hms.Hospital_Management_System.Service;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse.PhysicianInfo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentAssociationService {

    private final JdbcTemplate jdbcTemplate;
    private final DepartmentService departmentService;

    public DepartmentAssociationsResponse getAssociations(Integer id) {

        Department department =
                departmentService.getDepartmentById(id);

        // Get department head
        String headSql = """
                SELECT p.Name, p.Position
                FROM Department d
                JOIN Physician p ON d.Head = p.EmployeeID
                WHERE d.DepartmentID = ?
                """;

        PhysicianInfo head = jdbcTemplate.queryForObject(
                headSql,
                (rs, rowNum) -> new PhysicianInfo(
                        rs.getString("Name"),
                        rs.getString("Position")
                ),
                id
        );

        // Get affiliated physicians
        String physiciansSql = """
                SELECT p.Name, p.Position
                FROM Affiliated_With aw
                JOIN Physician p ON aw.Physician = p.EmployeeID
                WHERE aw.Department = ?
                ORDER BY aw.PrimaryAffiliation DESC, p.Name
                """;

        List<PhysicianInfo> physicians = jdbcTemplate.query(
                physiciansSql,
                (rs, rowNum) -> new PhysicianInfo(
                        rs.getString("Name"),
                        rs.getString("Position")
                ),
                id
        );

        return new DepartmentAssociationsResponse(
                department.getName(),
                head,
                physicians
        );
    }
}*/

package com.hms.Hospital_Management_System.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Entity.Physician;

import com.hms.Hospital_Management_System.Repository.PhysicianRepository;
import com.hms.Hospital_Management_System.Repository.AffiliatedWithRepository;

import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse.PhysicianInfo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentAssociationService {

    private final DepartmentService departmentService;
    private final PhysicianRepository physicianRepository;
    private final AffiliatedWithRepository affiliatedWithRepository;

    public DepartmentAssociationsResponse getAssociations(Integer id) {

        // Get department
        Department department =
                departmentService.getDepartmentById(id);

        // Get department head
        Physician head = physicianRepository
                .findById(department.getHead())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Department head not found"));

        PhysicianInfo headInfo = new PhysicianInfo(
                head.getName(),
                head.getPosition()
        );

        // Get affiliated physicians
        List<PhysicianInfo> physicians = affiliatedWithRepository
                .findByDepartmentIdOrderByPrimaryAffiliationDescPhysician_NameAsc(id)
                .stream()
                .map(a -> new PhysicianInfo(
                        a.getPhysician().getName(),
                        a.getPhysician().getPosition()
                ))
                .toList();

        return new DepartmentAssociationsResponse(
                department.getName(),
                headInfo,
                physicians
        );
    }
}



