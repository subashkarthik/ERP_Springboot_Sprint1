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
    name = "internal_faculties",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_internal_faculty_employee_number",
            columnNames = "employee_number"
        )
    }
)
public class InternalFaculty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
        name = "employee_number",
        nullable = false,
        length = 30
    )
    private String employeeNumber;

    @Column(
        name = "faculty_name",
        nullable = false,
        length = 100
    )
    private String facultyName;

    @Column(
        name = "department_name",
        nullable = false,
        length = 100
    )
    private String departmentName;

    @Column(
        name = "designation",
        length = 100
    )
    private String designation;

    @Column(
        name = "email",
        nullable = false,
        length = 100
    )
    private String email;

    @Column(
        name = "phone_number",
        length = 15
    )
    private String phoneNumber;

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

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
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