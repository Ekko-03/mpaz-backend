package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.PedagogicalReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedagogicalReportRepository extends JpaRepository<PedagogicalReportEntity, String> {
    List<PedagogicalReportEntity> findBySubjectTitleIgnoreCase(String subjectTitle);
}