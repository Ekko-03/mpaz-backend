package com.example.mpaz_backend.controller;

import com.example.mpaz_backend.model.*;
import com.example.mpaz_backend.model.enums.ReportStatus;
import com.example.mpaz_backend.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/docente")
@CrossOrigin(origins = "*")
public class DocenteController {

    private final SubjectRepository subjectRepository;
    private final UnitRepository unitRepository;
    private final OaRepository oaRepository;
    private final SubjectTestRepository testRepository;
    private final TeacherConfigRepository configRepository;
    private final PedagogicalReportRepository reportRepository;

    public DocenteController(
            SubjectRepository subjectRepository,
            UnitRepository unitRepository,
            OaRepository oaRepository,
            SubjectTestRepository testRepository,
            TeacherConfigRepository configRepository,
            PedagogicalReportRepository reportRepository
    ) {
        this.subjectRepository = subjectRepository;
        this.unitRepository = unitRepository;
        this.oaRepository = oaRepository;
        this.testRepository = testRepository;
        this.configRepository = configRepository;
        this.reportRepository = reportRepository;
    }

    @GetMapping("/subjects")
    public List<SubjectEntity> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @GetMapping("/subjects/{subjectId}/tests")
    public List<SubjectTestEntity> getTestsBySubject(@PathVariable String subjectId) {
        return testRepository.findBySubjectId(subjectId);
    }

    @PatchMapping("/tests/{testId}/publish")
    public ResponseEntity<SubjectTestEntity> toggleTestPublish(
            @PathVariable String testId,
            @RequestBody Map<String, Boolean> body
    ) {
        return testRepository.findById(testId)
                .map(test -> {
                    boolean publish = body.getOrDefault("isPublished", !test.isPublished());
                    test.setPublished(publish);
                    return ResponseEntity.ok(testRepository.save(test));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/subjects/{subjectId}/oas")
    public List<OaEntity> getOasBySubject(@PathVariable String subjectId) {
        List<String> unitIds = unitRepository.findBySubjectIdOrderByUnitNumberAsc(subjectId)
                .stream()
                .map(UnitEntity::getId)
                .toList();
        return unitIds.isEmpty() ? List.of() : oaRepository.findByUnitIdIn(unitIds);
    }

    @GetMapping("/configs")
    public List<TeacherConfigEntity> getAllConfigs() {
        return configRepository.findAll();
    }

    @PutMapping("/configs/{oaId}")
    public TeacherConfigEntity updateOaConfig(
            @PathVariable String oaId,
            @RequestBody TeacherConfigEntity request
    ) {
        TeacherConfigEntity config = configRepository.findById(oaId)
                .orElse(new TeacherConfigEntity(oaId, 3, true));
        config.setMaxAttemptsAllowed(request.getMaxAttemptsAllowed());
        config.setAssignedToStudents(request.isAssignedToStudents());
        return configRepository.save(config);
    }

    @GetMapping("/reports")
    public List<PedagogicalReportEntity> getReports(@RequestParam(required = false) String subjectTitle) {
        if (subjectTitle != null && !subjectTitle.isBlank()) {
            return reportRepository.findBySubjectTitleIgnoreCase(subjectTitle);
        }
        return reportRepository.findAll();
    }

    @PatchMapping("/reports/{reportId}/validate")
    public ResponseEntity<PedagogicalReportEntity> validateReport(
            @PathVariable String reportId,
            @RequestBody Map<String, String> body
    ) {
        return reportRepository.findById(reportId)
                .map(report -> {
                    report.setStatus(ReportStatus.VALIDADO);
                    report.setTeacherResponsible(body.getOrDefault("teacherName", "Prof. Roberto Gómez"));
                    return ResponseEntity.ok(reportRepository.save(report));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}