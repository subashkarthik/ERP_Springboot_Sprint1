
package com.escollege.erp.examination.internalmarks.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.escollege.erp.examination.internalmarks.dto.CreateStudentRequest;
import com.escollege.erp.examination.internalmarks.entity.InternalStudent;
import com.escollege.erp.examination.internalmarks.service.InternalStudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/internal-students")
public class InternalStudentController {

    private final InternalStudentService studentService;

    public InternalStudentController(
            InternalStudentService studentService) {

        this.studentService = studentService;
    }

    // 1. Create Student
    @PostMapping
    public ResponseEntity<InternalStudent> createStudent(
            @Valid @RequestBody CreateStudentRequest request) {

        InternalStudent student =
                studentService.createStudent(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(student);
    }

    // 2. Get All Students
    @GetMapping
    public ResponseEntity<List<InternalStudent>> getAllStudents() {

        return ResponseEntity.ok(
                studentService.getAllStudents());
    }

    // 3. Get Active Students
    @GetMapping("/active")
    public ResponseEntity<List<InternalStudent>> getActiveStudents() {

        return ResponseEntity.ok(
                studentService.getActiveStudents());
    }

    // 4. Get Student By Register Number
    @GetMapping("/register-number/{registerNumber}")
    public ResponseEntity<InternalStudent> getStudentByRegisterNumber(
            @PathVariable String registerNumber) {

        return ResponseEntity.ok(
                studentService.getStudentByRegisterNumber(registerNumber));
    }

    // 5. Get Students By Department
    @GetMapping("/department/{departmentName}")
    public ResponseEntity<List<InternalStudent>> getStudentsByDepartment(
            @PathVariable String departmentName) {

        return ResponseEntity.ok(
                studentService.getStudentsByDepartment(departmentName));
    }

    // 6. Get Students By Semester
    @GetMapping("/semester/{semester}")
    public ResponseEntity<List<InternalStudent>> getStudentsBySemester(
            @PathVariable Integer semester) {

        return ResponseEntity.ok(
                studentService.getStudentsBySemester(semester));
    }

    // 7. Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<InternalStudent> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id));
    }

    // 8. Update Student
    @PutMapping("/{id}")
    public ResponseEntity<InternalStudent> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody CreateStudentRequest request) {

        InternalStudent updatedStudent =
                studentService.updateStudent(id, request);

        return ResponseEntity.ok(updatedStudent);
    }

    // 9. Deactivate Student
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<InternalStudent> deactivateStudent(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.deactivateStudent(id));
    }

    // 10. Activate Student
    @PutMapping("/{id}/activate")
    public ResponseEntity<InternalStudent> activateStudent(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.activateStudent(id));
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<List<InternalStudent>> createStudentsBulk(
            @Valid @RequestBody List<@Valid CreateStudentRequest> requests) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudentsBulk(requests));
    }
}

