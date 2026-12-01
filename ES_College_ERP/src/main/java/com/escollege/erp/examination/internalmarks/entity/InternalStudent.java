
package com.escollege.erp.examination.internalmarks.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "internal_students",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_internal_student_register_number",
            columnNames = "register_number"
        )
    }
)
public class InternalStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
        name = "register_number",
        nullable = false,
        unique = true,
        length = 30
    )
    private String registerNumber;

    @Column(
        name = "student_name",
        nullable = false,
        length = 100
    )
    private String studentName;

    @Column(
        name = "department_name",
        nullable = false,
        length = 100
    )
    private String departmentName;

    @Column(
        name = "current_year",
        nullable = false
    )
    private Integer currentYear;

    @Column(
        name = "semester",
        nullable = false
    )
    private Integer semester;

    @Column(
        name = "section",
        length = 10
    )
    private String section;

    @Column(
        name = "email",
        length = 100
    )
    private String email;

    @Column(
        name = "is_active",
        nullable = false
    )
    private Boolean active = true;

    @Column(
        name = "created_at",
        nullable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getRegisterNumber() {
        return registerNumber;
    }

    public void setRegisterNumber(String registerNumber) {
        this.registerNumber = registerNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Integer getCurrentYear() {
        return currentYear;
    }

    public void setCurrentYear(Integer currentYear) {
        this.currentYear = currentYear;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

