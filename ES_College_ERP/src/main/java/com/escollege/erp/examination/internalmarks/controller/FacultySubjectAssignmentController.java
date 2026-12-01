package com.escollege.erp.examination.internalmarks.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.escollege.erp.examination.internalmarks.dto.CreateFacultySubjectAssignmentRequest;
import com.escollege.erp.examination.internalmarks.entity.FacultySubjectAssignment;
import com.escollege.erp.examination.internalmarks.service.FacultySubjectAssignmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/faculty-subject-assignments")
public class FacultySubjectAssignmentController {

    private final FacultySubjectAssignmentService assignmentService;

    public FacultySubjectAssignmentController(
            FacultySubjectAssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping
    public ResponseEntity<FacultySubjectAssignment> assignSubject(
            @RequestParam Long facultyId,
            @RequestParam Long subjectId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(assignmentService.assignSubject(facultyId, subjectId));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<FacultySubjectAssignment>> assignSubjectsBulk(
            @Valid @RequestBody List<@Valid CreateFacultySubjectAssignmentRequest> requests) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(assignmentService.assignSubjectsBulk(requests));
    }

    @GetMapping
    public ResponseEntity<List<FacultySubjectAssignment>> getAllAssignments() {
        return ResponseEntity.ok(assignmentService.getAllAssignments());
    }

    @GetMapping("/faculty/{facultyId}")
    public ResponseEntity<List<FacultySubjectAssignment>> getAssignmentsByFaculty(
            @PathVariable Long facultyId) {

        return ResponseEntity.ok(
                assignmentService.getAssignmentsByFaculty(facultyId));
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<FacultySubjectAssignment>> getAssignmentsBySubject(
            @PathVariable Long subjectId) {

        return ResponseEntity.ok(
                assignmentService.getAssignmentsBySubject(subjectId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<FacultySubjectAssignment>> getActiveAssignments() {
        return ResponseEntity.ok(assignmentService.getActiveAssignments());
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<FacultySubjectAssignment> deactivateAssignment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                assignmentService.deactivateAssignment(id));
    }
}