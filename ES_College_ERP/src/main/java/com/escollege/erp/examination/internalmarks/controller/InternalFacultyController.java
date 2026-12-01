package com.escollege.erp.examination.internalmarks.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.escollege.erp.examination.internalmarks.dto.CreateFacultyRequest;
import com.escollege.erp.examination.internalmarks.entity.InternalFaculty;
import com.escollege.erp.examination.internalmarks.service.InternalFacultyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/internal-faculties")
public class InternalFacultyController {

    private final InternalFacultyService facultyService;

    public InternalFacultyController(InternalFacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @PostMapping
    public ResponseEntity<InternalFaculty> createFaculty(
            @Valid @RequestBody CreateFacultyRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(facultyService.createFaculty(request));
    }

    // BULK CREATE
    @PostMapping("/bulk")
    public ResponseEntity<List<InternalFaculty>> createFacultiesBulk(
            @Valid @RequestBody List<@Valid CreateFacultyRequest> requests) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(facultyService.createFacultiesBulk(requests));
    }

    @GetMapping
    public ResponseEntity<List<InternalFaculty>> getAllFaculties() {
        return ResponseEntity.ok(facultyService.getAllFaculties());
    }

    @GetMapping("/active")
    public ResponseEntity<List<InternalFaculty>> getActiveFaculties() {
        return ResponseEntity.ok(facultyService.getActiveFaculties());
    }

    @GetMapping("/employee-number/{employeeNumber}")
    public ResponseEntity<InternalFaculty> getByEmployeeNumber(
            @PathVariable String employeeNumber) {

        return ResponseEntity.ok(
                facultyService.getFacultyByEmployeeNumber(employeeNumber));
    }

    @GetMapping("/department/{departmentName}")
    public ResponseEntity<List<InternalFaculty>> getByDepartment(
            @PathVariable String departmentName) {

        return ResponseEntity.ok(
                facultyService.getFacultiesByDepartment(departmentName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternalFaculty> getFacultyById(
            @PathVariable Long id) {

        return ResponseEntity.ok(facultyService.getFacultyById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternalFaculty> updateFaculty(
            @PathVariable Long id,
            @Valid @RequestBody CreateFacultyRequest request) {

        return ResponseEntity.ok(
                facultyService.updateFaculty(id, request));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<InternalFaculty> deactivateFaculty(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                facultyService.deactivateFaculty(id));
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<InternalFaculty> activateFaculty(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                facultyService.activateFaculty(id));
    }
}