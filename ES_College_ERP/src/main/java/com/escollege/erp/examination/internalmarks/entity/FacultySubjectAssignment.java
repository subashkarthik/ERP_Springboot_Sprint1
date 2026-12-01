package com.escollege.erp.examination.internalmarks.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(
    name = "faculty_subject_assignments",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_faculty_subject",
            columnNames = {"faculty_id", "subject_id"}
        )
    }
)
public class FacultySubjectAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "faculty_id", nullable = false)
    private InternalFaculty faculty;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private InternalSubject subject;

    private Boolean active = true;

    private LocalDateTime assignedAt;

    @PrePersist
    protected void onCreate() {
        assignedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public InternalFaculty getFaculty() {
        return faculty;
    }

    public void setFaculty(InternalFaculty faculty) {
        this.faculty = faculty;
    }

    public InternalSubject getSubject() {
        return subject;
    }

    public void setSubject(InternalSubject subject) {
        this.subject = subject;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }
}