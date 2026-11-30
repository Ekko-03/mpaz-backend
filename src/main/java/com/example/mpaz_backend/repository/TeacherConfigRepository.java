package com.example.mpaz_backend.repository;

import com.example.mpaz_backend.model.TeacherConfigEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherConfigRepository extends JpaRepository<TeacherConfigEntity, String> {
}