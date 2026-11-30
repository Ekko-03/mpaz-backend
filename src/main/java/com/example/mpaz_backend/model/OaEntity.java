package com.example.mpaz_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "oas")
public class OaEntity {

    @Id
    private String id;
    private String unitId;
    private String code;

    @Column(length = 1000)
    private String description;

    public OaEntity() {}

    public OaEntity(String id, String unitId, String code, String description) {
        this.id = id;
        this.unitId = unitId;
        this.code = code;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUnitId() { return unitId; }
    public void setUnitId(String unitId) { this.unitId = unitId; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}