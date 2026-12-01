
package com.escollege.erp.examination.internalmarks.service;

import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.escollege.erp.examination.internalmarks.dto.CreateStudentRequest;
import com.escollege.erp.examination.internalmarks.entity.InternalStudent;
import com.escollege.erp.examination.internalmarks.exception.DuplicateResourceException;
import com.escollege.erp.examination.internalmarks.exception.ResourceNotFoundException;
import com.escollege.erp.examination.internalmarks.repository.InternalStudentRepository;

@Service
@Transactional(readOnly = true)
public class InternalStudentService {

    private final InternalStudentRepository studentRepository;

    public InternalStudentService(
            InternalStudentRepository studentRepository) {

        this.studentRepository = studentRepository;
    }

    // 1. Create Student
    @Transactional
    public InternalStudent createStudent(CreateStudentRequest request) {

        String registerNumber = request.getRegisterNumber()
                .trim().toUpperCase();

        if (studentRepository.existsByRegisterNumber(registerNumber)) {
            throw new DuplicateResourceException(
                    "Student already exists with register number: "
                            + registerNumber);
        }

        InternalStudent student = new InternalStudent();

        student.setRegisterNumber(registerNumber);
        student.setStudentName(request.getStudentName().trim());
        student.setDepartmentName(request.getDepartmentName().trim());
        student.setCurrentYear(request.getCurrentYear());
        student.setSemester(request.getSemester());
        student.setSection(request.getSection());
        student.setEmail(request.getEmail());
        student.setActive(true);

        return studentRepository.save(student);
    }

    // 2. Get All Students
    public List<InternalStudent> getAllStudents() {

        return studentRepository.findAll();
    }

    // 3. Get Student By ID
    public InternalStudent getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));
    }

    // 4. Get Student By Register Number
    public InternalStudent getStudentByRegisterNumber(
            String registerNumber) {

        return studentRepository
                .findByRegisterNumber(registerNumber.trim().toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with register number: "
                                + registerNumber));
    }

    // 5. Get Students By Department
    public List<InternalStudent> getStudentsByDepartment(
            String departmentName) {

        return studentRepository.findByDepartmentName(departmentName);
    }

    // 6. Get Active Students
    public List<InternalStudent> getActiveStudents() {

        return studentRepository.findByActiveTrue();
    }

    // 7. Get Students By Semester
    public List<InternalStudent> getStudentsBySemester(
            Integer semester) {

        return studentRepository.findBySemester(semester);
    }

    // 8. Update Student
    @Transactional
    public InternalStudent updateStudent(
            Long id,
            CreateStudentRequest request) {

        InternalStudent student = getStudentById(id);

        String registerNumber = request.getRegisterNumber()
                .trim().toUpperCase();

        boolean duplicate = studentRepository
                .findByRegisterNumber(registerNumber)
                .filter(existing -> !existing.getId().equals(id))
                .isPresent();

        if (duplicate) {
            throw new DuplicateResourceException(
                    "Register number already belongs to another student: "
                            + registerNumber);
        }

        student.setRegisterNumber(registerNumber);
        student.setStudentName(request.getStudentName().trim());
        student.setDepartmentName(request.getDepartmentName().trim());
        student.setCurrentYear(request.getCurrentYear());
        student.setSemester(request.getSemester());
        student.setSection(request.getSection());
        student.setEmail(request.getEmail());

        return studentRepository.save(student);
    }

    // 9. Deactivate Student
    @Transactional
    public InternalStudent deactivateStudent(Long id) {

        InternalStudent student = getStudentById(id);

        if (Boolean.FALSE.equals(student.getActive())) {
            throw new IllegalArgumentException(
                    "Student is already inactive");
        }

        student.setActive(false);

        return studentRepository.save(student);
    }

    // 10. Activate Student
    @Transactional
    public InternalStudent activateStudent(Long id) {

        InternalStudent student = getStudentById(id);

        if (Boolean.TRUE.equals(student.getActive())) {
            throw new IllegalArgumentException(
                    "Student is already active");
        }

        student.setActive(true);

        return studentRepository.save(student);
    }
    
    @Transactional
    public List<InternalStudent> createStudentsBulk(
            List<CreateStudentRequest> requests) {

        List<InternalStudent> students = new ArrayList<>();

        for (CreateStudentRequest request : requests) {
            students.add(createStudent(request));
        }

        return students;
    }
}

