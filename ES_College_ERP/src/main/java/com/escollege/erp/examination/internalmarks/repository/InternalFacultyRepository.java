package com.escollege.erp.examination.internalmarks.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escollege.erp.examination.internalmarks.entity.InternalFaculty;

@Repository
public interface InternalFacultyRepository
        extends JpaRepository<InternalFaculty, Long> {

    Optional<InternalFaculty> findByEmployeeNumber(String employeeNumber);

    boolean existsByEmployeeNumber(String employeeNumber);

    List<InternalFaculty> findByDepartmentName(String departmentName);

    List<InternalFaculty> findByActiveTrue();

}