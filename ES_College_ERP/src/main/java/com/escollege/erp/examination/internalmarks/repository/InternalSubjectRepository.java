package com.escollege.erp.examination.internalmarks.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escollege.erp.examination.internalmarks.entity.InternalSubject;

@Repository
public interface InternalSubjectRepository
        extends JpaRepository<InternalSubject, Long> {

    Optional<InternalSubject> findBySubjectCode(String subjectCode);

    boolean existsBySubjectCode(String subjectCode);

    List<InternalSubject> findByDepartmentName(String departmentName);

    List<InternalSubject> findBySemester(Integer semester);

    List<InternalSubject> findByDepartmentNameAndSemester(
            String departmentName, Integer semester);

    List<InternalSubject> findByActiveTrue();
}