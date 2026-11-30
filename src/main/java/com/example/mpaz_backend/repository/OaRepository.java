package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.OaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OaRepository extends JpaRepository<OaEntity, String> {
    List<OaEntity> findByUnitId(String unitId);
    List<OaEntity> findByUnitIdIn(List<String> unitIds);
}