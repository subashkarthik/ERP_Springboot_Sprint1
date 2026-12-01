package com.escollege.erp.examination.internalmarks.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.escollege.erp.examination.internalmarks.dto.CreateSubjectRequest;
import com.escollege.erp.examination.internalmarks.entity.InternalSubject;
import com.escollege.erp.examination.internalmarks.service.InternalSubjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/internal-subjects")
public class InternalSubjectController {

    private final InternalSubjectService subjectService;

    public InternalSubjectController(InternalSubjectService subjectService) {
        this.subjectService = subjectService;
    }

    // CREATE SINGLE SUBJECT
    @PostMapping
    public ResponseEntity<InternalSubject> createSubject(
            @Valid @RequestBody CreateSubjectRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subjectService.createSubject(request));
    }

    // BULK CREATE SUBJECTS
    @PostMapping("/bulk")
    public ResponseEntity<List<InternalSubject>> createSubjectsBulk(
            @Valid @RequestBody List<@Valid CreateSubjectRequest> requests) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subjectService.createSubjectsBulk(requests));
    }

    // GET ALL SUBJECTS
    @GetMapping
    public ResponseEntity<List<InternalSubject>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    // GET ACTIVE SUBJECTS
    @GetMapping("/active")
    public ResponseEntity<List<InternalSubject>> getActiveSubjects() {
        return ResponseEntity.ok(subjectService.getActiveSubjects());
    }

    // GET SUBJECT BY CODE
    @GetMapping("/code/{subjectCode}")
    public ResponseEntity<InternalSubject> getSubjectByCode(
            @PathVariable String subjectCode) {

        return ResponseEntity.ok(
                subjectService.getSubjectByCode(subjectCode));
    }

    // GET SUBJECTS BY DEPARTMENT
    @GetMapping("/department/{departmentName}")
    public ResponseEntity<List<InternalSubject>> getSubjectsByDepartment(
            @PathVariable String departmentName) {

        return ResponseEntity.ok(
                subjectService.getSubjectsByDepartment(departmentName));
    }

    // GET SUBJECTS BY SEMESTER
    @GetMapping("/semester/{semester}")
    public ResponseEntity<List<InternalSubject>> getSubjectsBySemester(
            @PathVariable Integer semester) {

        return ResponseEntity.ok(
                subjectService.getSubjectsBySemester(semester));
    }

    // GET SUBJECT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<InternalSubject> getSubjectById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subjectService.getSubjectById(id));
    }

    // UPDATE SUBJECT
    @PutMapping("/{id}")
    public ResponseEntity<InternalSubject> updateSubject(
            @PathVariable Long id,
            @Valid @RequestBody CreateSubjectRequest request) {

        return ResponseEntity.ok(
                subjectService.updateSubject(id, request));
    }

    // DEACTIVATE SUBJECT
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<InternalSubject> deactivateSubject(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subjectService.deactivateSubject(id));
    }

    // ACTIVATE SUBJECT
    @PutMapping("/{id}/activate")
    public ResponseEntity<InternalSubject> activateSubject(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subjectService.activateSubject(id));
    }
}