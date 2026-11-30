package com.example.mpaz_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "units")
public class UnitEntity {

    @Id
    private String id;
    private String subjectId;
    private String title;
    private int unitNumber;

    public UnitEntity() {}

    public UnitEntity(String id, String subjectId, String title, int unitNumber) {
        this.id = id;
        this.subjectId = subjectId;
        this.title = title;
        this.unitNumber = unitNumber;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getUnitNumber() { return unitNumber; }
    public void setUnitNumber(int unitNumber) { this.unitNumber = unitNumber; }
}