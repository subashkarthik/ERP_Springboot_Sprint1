package com.escollege.erp.examination.internalmarks.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.escollege.erp.examination.internalmarks.dto.CreateFacultyRequest;
import com.escollege.erp.examination.internalmarks.entity.InternalFaculty;
import com.escollege.erp.examination.internalmarks.exception.DuplicateResourceException;
import com.escollege.erp.examination.internalmarks.exception.ResourceNotFoundException;
import com.escollege.erp.examination.internalmarks.repository.InternalFacultyRepository;

@Service
@Transactional(readOnly = true)
public class InternalFacultyService {

    private final InternalFacultyRepository facultyRepository;

    public InternalFacultyService(InternalFacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    // 1. Create Faculty
    @Transactional
    public InternalFaculty createFaculty(CreateFacultyRequest request) {

        String employeeNumber = normalizeEmployeeNumber(
                request.getEmployeeNumber());

        if (facultyRepository.existsByEmployeeNumber(employeeNumber)) {
            throw new DuplicateResourceException(
                    "Faculty already exists with employee number: "
                            + employeeNumber);
        }

        InternalFaculty faculty = new InternalFaculty();

        faculty.setEmployeeNumber(employeeNumber);
        faculty.setFacultyName(request.getFacultyName().trim());
        faculty.setDepartmentName(request.getDepartmentName().trim());
        faculty.setDesignation(normalizeOptional(request.getDesignation()));
        faculty.setEmail(request.getEmail().trim().toLowerCase(Locale.ROOT));
        faculty.setPhoneNumber(normalizeOptional(request.getPhoneNumber()));
        faculty.setActive(true);

        return facultyRepository.save(faculty);
    }

    // 2. Get All Faculties
    public List<InternalFaculty> getAllFaculties() {
        return facultyRepository.findAll();
    }

    // 3. Get Faculty By ID
    public InternalFaculty getFacultyById(Long id) {

        return facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Faculty not found with ID: " + id));
    }

    // 4. Get Faculty By Employee Number
    public InternalFaculty getFacultyByEmployeeNumber(String employeeNumber) {

        return facultyRepository
                .findByEmployeeNumber(normalizeEmployeeNumber(employeeNumber))
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Faculty not found with employee number: "
                                + employeeNumber));
    }

    // 5. Get Faculties By Department
    public List<InternalFaculty> getFacultiesByDepartment(
            String departmentName) {

        return facultyRepository.findByDepartmentName(departmentName.trim());
    }

    // 6. Get Active Faculties
    public List<InternalFaculty> getActiveFaculties() {
        return facultyRepository.findByActiveTrue();
    }

    // 7. Update Faculty
    @Transactional
    public InternalFaculty updateFaculty(
            Long id, CreateFacultyRequest request) {

        InternalFaculty faculty = getFacultyById(id);

        String employeeNumber = normalizeEmployeeNumber(
                request.getEmployeeNumber());

        facultyRepository.findByEmployeeNumber(employeeNumber)
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new DuplicateResourceException(
                                "Employee number already belongs to another faculty");
                    }
                });

        faculty.setEmployeeNumber(employeeNumber);
        faculty.setFacultyName(request.getFacultyName().trim());
        faculty.setDepartmentName(request.getDepartmentName().trim());
        faculty.setDesignation(normalizeOptional(request.getDesignation()));
        faculty.setEmail(request.getEmail().trim().toLowerCase(Locale.ROOT));
        faculty.setPhoneNumber(normalizeOptional(request.getPhoneNumber()));

        return facultyRepository.save(faculty);
    }

    // 8. Deactivate Faculty
    @Transactional
    public InternalFaculty deactivateFaculty(Long id) {

        InternalFaculty faculty = getFacultyById(id);

        if (!Boolean.TRUE.equals(faculty.getActive())) {
            throw new IllegalArgumentException(
                    "Faculty is already inactive");
        }

        faculty.setActive(false);

        return facultyRepository.save(faculty);
    }

    // 9. Activate Faculty
    @Transactional
    public InternalFaculty activateFaculty(Long id) {

        InternalFaculty faculty = getFacultyById(id);

        if (Boolean.TRUE.equals(faculty.getActive())) {
            throw new IllegalArgumentException(
                    "Faculty is already active");
        }

        faculty.setActive(true);

        return facultyRepository.save(faculty);
    }

    // Helper: Normalize Employee Number
    private String normalizeEmployeeNumber(String employeeNumber) {

        if (employeeNumber == null) {
            throw new IllegalArgumentException(
                    "Employee number is required");
        }

        return employeeNumber.trim().toUpperCase(Locale.ROOT);
    }

    // Helper: Normalize Optional Fields
    private String normalizeOptional(String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
    
    @Transactional
    public List<InternalFaculty> createFacultiesBulk(
            List<CreateFacultyRequest> requests) {

        List<InternalFaculty> faculties = new ArrayList<>();

        for (CreateFacultyRequest request : requests) {
            faculties.add(createFaculty(request));
        }

        return faculties;
    }
}