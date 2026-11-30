package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.ContentEntity;
import com.example.mpaz_backend.model.enums.ContentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContentRepository extends JpaRepository<ContentEntity, String> {
    List<ContentEntity> findByOaId(String oaId);
    List<ContentEntity> findByOaIdAndStatus(String oaId, ContentStatus status);
}