package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.SubjectTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubjectTestRepository extends JpaRepository<SubjectTestEntity, String> {
    List<SubjectTestEntity> findBySubjectId(String subjectId);
    List<SubjectTestEntity> findBySubjectIdAndIsPublishedTrue(String subjectId);
}