package com.example.mpaz_backend.model;

import com.example.mpaz_backend.model.enums.SubjectType;
import jakarta.persistence.*;

@Entity
@Table(name = "subjects")
public class SubjectEntity {

    @Id
    private String id;
    private String title;

    @Enumerated(EnumType.STRING)
    private SubjectType type;

    public SubjectEntity() {}

    public SubjectEntity(String id, String title, SubjectType type) {
        this.id = id;
        this.title = title;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public SubjectType getType() { return type; }
    public void setType(SubjectType type) { this.type = type; }
}