package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.UnitEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UnitRepository extends JpaRepository<UnitEntity, String> {
    List<UnitEntity> findBySubjectIdOrderByUnitNumberAsc(String subjectId);
}