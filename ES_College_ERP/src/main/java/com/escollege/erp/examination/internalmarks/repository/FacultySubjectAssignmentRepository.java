package com.escollege.erp.examination.internalmarks.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escollege.erp.examination.internalmarks.entity.FacultySubjectAssignment;

@Repository
public interface FacultySubjectAssignmentRepository
        extends JpaRepository<FacultySubjectAssignment, Long> {

    List<FacultySubjectAssignment> findByFaculty_Id(Long facultyId);

    List<FacultySubjectAssignment> findBySubject_Id(Long subjectId);

    List<FacultySubjectAssignment> findByActiveTrue();

    boolean existsByFaculty_IdAndSubject_Id(
            Long facultyId, Long subjectId);
}