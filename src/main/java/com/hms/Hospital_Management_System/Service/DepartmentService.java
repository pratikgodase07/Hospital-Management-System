
package com.hms.Hospital_Management_System.Service;

import java.util.List;
import java.util.Comparator;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import com.hms.Hospital_Management_System.DTO.DepartmentDTO;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse;
import com.hms.Hospital_Management_System.DTO.DepartmentAssociationsResponse.PhysicianInfo;

import com.hms.Hospital_Management_System.Entity.Department;
import com.hms.Hospital_Management_System.Entity.Physician;

import com.hms.Hospital_Management_System.Repository.DepartmentRepository;
import com.hms.Hospital_Management_System.Repository.PhysicianRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repository;
    private final PhysicianRepository physicianRepository;

    // 1. Get all departments
    public List<DepartmentDTO> getAllDepartments() {

        return repository.findAll()
                .stream()
                .map(p -> new DepartmentDTO(
                        p.getDepartmentId(),
                        p.getName(),
                        p.getHead()
                ))
                .toList();
    }

    // 2. Get department by ID
    public Department getDepartmentById(Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Department not found"
                ));
    }

    // 3. Get department head and associated physicians
    @Transactional(readOnly = true)
    public DepartmentAssociationsResponse getAssociations(Integer id) {

        Department department = getDepartmentById(id);

        Physician head = physicianRepository
                .findById(department.getHead())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Department head not found"
                ));

        PhysicianInfo headInfo = new PhysicianInfo(
                head.getName(),
                head.getPosition()
        );

        List<PhysicianInfo> physicians = department.getPhysicians()
                .stream()
                .sorted(Comparator.comparing(Physician::getName))
                .map(p -> new PhysicianInfo(
                        p.getName(),
                        p.getPosition()
                ))
                .toList();

        return new DepartmentAssociationsResponse(
                department.getName(),
                headInfo,
                physicians
        );
    }

    // 4. Add department
    public Department addDepartment(Department department) {

        if (department.getDepartmentId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Department ID is required"
            );
        }

        if (repository.existsById(department.getDepartmentId())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Department ID already exists"
            );
        }

        if (repository.existsByName(department.getName())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Department name already exists"
            );
        }

        validateDepartmentHead(department.getHead());

        return repository.save(department);
    }

    // 5. Update department
    @Transactional
    public Department updateDepartment(Integer id, Department department) {

        Department existing = getDepartmentById(id);

        if (repository.existsByNameAndDepartmentIdNot(
                department.getName(), id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Department name already exists"
            );
        }

        validateDepartmentHead(department.getHead());

        existing.setName(department.getName());
        existing.setHead(department.getHead());

        return repository.save(existing);
    }

    // 6. Delete department
    @Transactional
    public void deleteDepartment(Integer id) {

        Department existing = getDepartmentById(id);

        if (!existing.getPhysicians().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete department with related records"
            );
        }

        try {

            repository.delete(existing);
            repository.flush();

        } catch (DataIntegrityViolationException e) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete department with related records"
            );
        }
    }

    // 7. Validate department head
    private void validateDepartmentHead(Integer headId) {

        if (headId == null || !physicianRepository.existsById(headId)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Department head does not exist"
            );
        }
    }
}
