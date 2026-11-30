package com.example.mpaz_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subject_tests")
public class SubjectTestEntity {

    @Id
    private String id;
    private String subjectId;
    private String title;
    private String description;
    private boolean isPublished;

    public SubjectTestEntity() {}

    public SubjectTestEntity(String id, String subjectId, String title, String description, boolean isPublished) {
        this.id = id;
        this.subjectId = subjectId;
        this.title = title;
        this.description = description;
        this.isPublished = isPublished;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isPublished() { return isPublished; }
    public void setPublished(boolean published) { isPublished = published; }
}