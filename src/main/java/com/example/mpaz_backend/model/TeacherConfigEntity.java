package com.example.mpaz_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher_configs")
public class TeacherConfigEntity {

    @Id
    private String oaId;
    private int maxAttemptsAllowed;
    private boolean isAssignedToStudents;

    public TeacherConfigEntity() {}

    public TeacherConfigEntity(String oaId, int maxAttemptsAllowed, boolean isAssignedToStudents) {
        this.oaId = oaId;
        this.maxAttemptsAllowed = maxAttemptsAllowed;
        this.isAssignedToStudents = isAssignedToStudents;
    }

    public String getOaId() { return oaId; }
    public void setOaId(String oaId) { this.oaId = oaId; }
    public int getMaxAttemptsAllowed() { return maxAttemptsAllowed; }
    public void setMaxAttemptsAllowed(int maxAttemptsAllowed) { this.maxAttemptsAllowed = maxAttemptsAllowed; }
    public boolean isAssignedToStudents() { return isAssignedToStudents; }
    public void setAssignedToStudents(boolean assignedToStudents) { isAssignedToStudents = assignedToStudents; }
}