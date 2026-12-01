package com.escollege.erp.examination.internalmarks.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escollege.erp.examination.internalmarks.entity.InternalStudent;

@Repository
public interface InternalStudentRepository
        extends JpaRepository<InternalStudent, Long> {

    // Find student using register number
    Optional<InternalStudent> findByRegisterNumber(String registerNumber);

    // Check duplicate register number
    boolean existsByRegisterNumber(String registerNumber);

    // Find students by department
    List<InternalStudent> findByDepartmentName(String departmentName);

    // Find active students
    List<InternalStudent> findByActiveTrue();

    // Find students by semester
    List<InternalStudent> findBySemester(Integer semester);

    // Find students by department and semester
    List<InternalStudent> findByDepartmentNameAndSemester(
            String departmentName,
            Integer semester
    );
}