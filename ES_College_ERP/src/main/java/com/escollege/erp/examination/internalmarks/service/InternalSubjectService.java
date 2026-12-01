package com.escollege.erp.examination.internalmarks.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.escollege.erp.examination.internalmarks.dto.CreateSubjectRequest;
import com.escollege.erp.examination.internalmarks.entity.InternalSubject;
import com.escollege.erp.examination.internalmarks.exception.DuplicateResourceException;
import com.escollege.erp.examination.internalmarks.exception.ResourceNotFoundException;
import com.escollege.erp.examination.internalmarks.repository.InternalSubjectRepository;

@Service
@Transactional(readOnly = true)
public class InternalSubjectService {

    private final InternalSubjectRepository subjectRepository;

    public InternalSubjectService(
            InternalSubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    // CREATE SINGLE SUBJECT
    @Transactional
    public InternalSubject createSubject(CreateSubjectRequest request) {

        String subjectCode = normalizeCode(request.getSubjectCode());

        if (subjectRepository.existsBySubjectCode(subjectCode)) {
            throw new DuplicateResourceException(
                    "Subject already exists with code: " + subjectCode);
        }

        InternalSubject subject = new InternalSubject();

        subject.setSubjectCode(subjectCode);
        subject.setSubjectName(request.getSubjectName().trim());
        subject.setDepartmentName(request.getDepartmentName().trim());
        subject.setSemester(request.getSemester());
        subject.setCredits(request.getCredits());
        subject.setMaxMarks(request.getMaxMarks());
        subject.setActive(true);

        return subjectRepository.save(subject);
    }

    // BULK CREATE SUBJECTS
    @Transactional
    public List<InternalSubject> createSubjectsBulk(
            List<CreateSubjectRequest> requests) {

        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException(
                    "Subject list cannot be empty");
        }

        Set<String> subjectCodes = new HashSet<>();

        // CHECK DUPLICATES INSIDE REQUEST
        for (CreateSubjectRequest request : requests) {

            String code = normalizeCode(request.getSubjectCode());

            if (!subjectCodes.add(code)) {
                throw new DuplicateResourceException(
                        "Duplicate subject code in request: " + code);
            }

            if (subjectRepository.existsBySubjectCode(code)) {
                throw new DuplicateResourceException(
                        "Subject already exists with code: " + code);
            }
        }

        // CREATE ALL SUBJECTS
        List<InternalSubject> subjects = new ArrayList<>();

        for (CreateSubjectRequest request : requests) {
            subjects.add(createSubject(request));
        }

        return subjects;
    }

    // GET ALL SUBJECTS
    public List<InternalSubject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    // GET SUBJECT BY ID
    public InternalSubject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with ID: " + id));
    }

    // GET SUBJECT BY CODE
    public InternalSubject getSubjectByCode(String subjectCode) {
        return subjectRepository.findBySubjectCode(
                normalizeCode(subjectCode))
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with code: " + subjectCode));
    }

    // GET BY DEPARTMENT
    public List<InternalSubject> getSubjectsByDepartment(
            String departmentName) {

        return subjectRepository.findByDepartmentName(
                departmentName.trim());
    }

    // GET BY SEMESTER
    public List<InternalSubject> getSubjectsBySemester(Integer semester) {
        return subjectRepository.findBySemester(semester);
    }

    // GET BY DEPARTMENT AND SEMESTER
    public List<InternalSubject> getSubjectsByDepartmentAndSemester(
            String departmentName, Integer semester) {

        return subjectRepository.findByDepartmentNameAndSemester(
                departmentName.trim(), semester);
    }

    // GET ACTIVE SUBJECTS
    public List<InternalSubject> getActiveSubjects() {
        return subjectRepository.findByActiveTrue();
    }

    // UPDATE SUBJECT
    @Transactional
    public InternalSubject updateSubject(
            Long id, CreateSubjectRequest request) {

        InternalSubject subject = getSubjectById(id);

        String subjectCode = normalizeCode(request.getSubjectCode());

        subjectRepository.findBySubjectCode(subjectCode).ifPresent(existing -> {

            if (!existing.getId().equals(id)) {
                throw new DuplicateResourceException(
                        "Subject code already exists: " + subjectCode);
            }
        });

        subject.setSubjectCode(subjectCode);
        subject.setSubjectName(request.getSubjectName().trim());
        subject.setDepartmentName(request.getDepartmentName().trim());
        subject.setSemester(request.getSemester());
        subject.setCredits(request.getCredits());
        subject.setMaxMarks(request.getMaxMarks());

        return subjectRepository.save(subject);
    }

    // DEACTIVATE SUBJECT
    @Transactional
    public InternalSubject deactivateSubject(Long id) {

        InternalSubject subject = getSubjectById(id);

        if (!Boolean.TRUE.equals(subject.getActive())) {
            throw new IllegalArgumentException(
                    "Subject is already inactive");
        }

        subject.setActive(false);

        return subjectRepository.save(subject);
    }

    // ACTIVATE SUBJECT
    @Transactional
    public InternalSubject activateSubject(Long id) {

        InternalSubject subject = getSubjectById(id);

        if (Boolean.TRUE.equals(subject.getActive())) {
            throw new IllegalArgumentException(
                    "Subject is already active");
        }

        subject.setActive(true);

        return subjectRepository.save(subject);
    }

    // NORMALIZE SUBJECT CODE
    private String normalizeCode(String subjectCode) {

        if (subjectCode == null || subjectCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Subject code cannot be empty");
        }

        return subjectCode.trim().toUpperCase(Locale.ROOT);
    }
}