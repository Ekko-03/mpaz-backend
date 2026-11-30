package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.SubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<SubjectEntity, String> {
}