package com.example.mpaz_backend.model;

import com.example.mpaz_backend.model.enums.ContentOrigin;
import com.example.mpaz_backend.model.enums.ContentStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "contents")
public class ContentEntity {

    @Id
    private String id;
    private String oaId;
    private String title;

    @Column(length = 4000)
    private String body;

    @Enumerated(EnumType.STRING)
    private ContentStatus status;

    @Enumerated(EnumType.STRING)
    private ContentOrigin origin;

    public ContentEntity() {}

    public ContentEntity(String id, String oaId, String title, String body, ContentStatus status, ContentOrigin origin) {
        this.id = id;
        this.oaId = oaId;
        this.title = title;
        this.body = body;
        this.status = status;
        this.origin = origin;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getOaId() { return oaId; }
    public void setOaId(String oaId) { this.oaId = oaId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public ContentStatus getStatus() { return status; }
    public void setStatus(ContentStatus status) { this.status = status; }
    public ContentOrigin getOrigin() { return origin; }
    public void setOrigin(ContentOrigin origin) { this.origin = origin; }
}