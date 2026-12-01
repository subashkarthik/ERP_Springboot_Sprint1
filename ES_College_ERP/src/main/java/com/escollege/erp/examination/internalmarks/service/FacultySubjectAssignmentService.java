package com.escollege.erp.examination.internalmarks.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.escollege.erp.examination.internalmarks.dto.CreateFacultySubjectAssignmentRequest;
import com.escollege.erp.examination.internalmarks.entity.FacultySubjectAssignment;
import com.escollege.erp.examination.internalmarks.entity.InternalFaculty;
import com.escollege.erp.examination.internalmarks.entity.InternalSubject;
import com.escollege.erp.examination.internalmarks.exception.ResourceNotFoundException;
import com.escollege.erp.examination.internalmarks.repository.FacultySubjectAssignmentRepository;
import com.escollege.erp.examination.internalmarks.repository.InternalFacultyRepository;
import com.escollege.erp.examination.internalmarks.repository.InternalSubjectRepository;

@Service
public class FacultySubjectAssignmentService {

    private final FacultySubjectAssignmentRepository assignmentRepository;
    private final InternalFacultyRepository facultyRepository;
    private final InternalSubjectRepository subjectRepository;

    public FacultySubjectAssignmentService(
            FacultySubjectAssignmentRepository assignmentRepository,
            InternalFacultyRepository facultyRepository,
            InternalSubjectRepository subjectRepository) {

        this.assignmentRepository = assignmentRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
    }

    @Transactional
    public FacultySubjectAssignment assignSubject(Long facultyId, Long subjectId) {

        InternalFaculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Faculty not found with ID: " + facultyId));

        InternalSubject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with ID: " + subjectId));

        if (!Boolean.TRUE.equals(faculty.getActive())) {
            throw new IllegalArgumentException("Faculty is inactive");
        }

        if (!Boolean.TRUE.equals(subject.getActive())) {
            throw new IllegalArgumentException("Subject is inactive");
        }

        if (assignmentRepository.existsByFaculty_IdAndSubject_Id(facultyId, subjectId)) {
            throw new IllegalArgumentException("Faculty already assigned to this subject");
        }

        FacultySubjectAssignment assignment = new FacultySubjectAssignment();

        assignment.setFaculty(faculty);
        assignment.setSubject(subject);
        assignment.setActive(true);

        return assignmentRepository.save(assignment);
    }

    @Transactional
    public List<FacultySubjectAssignment> assignSubjectsBulk(
            List<CreateFacultySubjectAssignmentRequest> requests) {

        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException("Assignment list cannot be empty");
        }

        Set<String> uniqueAssignments = new HashSet<>();

        for (CreateFacultySubjectAssignmentRequest request : requests) {

            Long facultyId = request.getFacultyId();
            Long subjectId = request.getSubjectId();

            String key = facultyId + "-" + subjectId;

            if (!uniqueAssignments.add(key)) {
                throw new IllegalArgumentException(
                        "Duplicate assignment in request: " + key);
            }

            if (assignmentRepository.existsByFaculty_IdAndSubject_Id(facultyId, subjectId)) {
                throw new IllegalArgumentException(
                        "Assignment already exists for Faculty ID: " + facultyId
                        + " and Subject ID: " + subjectId);
            }

            validateFacultyAndSubject(facultyId, subjectId);
        }

        List<FacultySubjectAssignment> assignments = new ArrayList<>();

        for (CreateFacultySubjectAssignmentRequest request : requests) {

            assignments.add(assignSubject(
                    request.getFacultyId(),
                    request.getSubjectId()));
        }

        return assignments;
    }

    private void validateFacultyAndSubject(Long facultyId, Long subjectId) {

        InternalFaculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Faculty not found with ID: " + facultyId));

        InternalSubject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with ID: " + subjectId));

        if (!Boolean.TRUE.equals(faculty.getActive())) {
            throw new IllegalArgumentException("Faculty is inactive: " + facultyId);
        }

        if (!Boolean.TRUE.equals(subject.getActive())) {
            throw new IllegalArgumentException("Subject is inactive: " + subjectId);
        }
    }

    public List<FacultySubjectAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public List<FacultySubjectAssignment> getAssignmentsByFaculty(Long facultyId) {
        return assignmentRepository.findByFaculty_Id(facultyId);
    }

    public List<FacultySubjectAssignment> getAssignmentsBySubject(Long subjectId) {
        return assignmentRepository.findBySubject_Id(subjectId);
    }

    public List<FacultySubjectAssignment> getActiveAssignments() {
        return assignmentRepository.findByActiveTrue();
    }

    @Transactional
    public FacultySubjectAssignment deactivateAssignment(Long id) {

        FacultySubjectAssignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assignment not found with ID: " + id));

        assignment.setActive(false);

        return assignmentRepository.save(assignment);
    }
}