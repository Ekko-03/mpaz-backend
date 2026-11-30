package com.example.mpaz_backend.controller;

import com.example.mpaz_backend.model.*;
import com.example.mpaz_backend.model.enums.ContentStatus;
import com.example.mpaz_backend.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class StudentAndUtpController {

    private final SubjectRepository subjectRepository;
    private final UnitRepository unitRepository;
    private final OaRepository oaRepository;
    private final ContentRepository contentRepository;
    private final SubjectTestRepository testRepository;
    private final PedagogicalReportRepository reportRepository;

    public StudentAndUtpController(
            SubjectRepository subjectRepository,
            UnitRepository unitRepository,
            OaRepository oaRepository,
            ContentRepository contentRepository,
            SubjectTestRepository testRepository,
            PedagogicalReportRepository reportRepository
    ) {
        this.subjectRepository = subjectRepository;
        this.unitRepository = unitRepository;
        this.oaRepository = oaRepository;
        this.contentRepository = contentRepository;
        this.testRepository = testRepository;
        this.reportRepository = reportRepository;
    }

    @GetMapping("/subjects")
    public List<SubjectEntity> getSubjects() {
        return subjectRepository.findAll();
    }

    @GetMapping("/subjects/{subjectId}/units")
    public List<UnitEntity> getUnits(@PathVariable String subjectId) {
        return unitRepository.findBySubjectIdOrderByUnitNumberAsc(subjectId);
    }

    @GetMapping("/units/{unitId}/oas")
    public List<OaEntity> getOas(@PathVariable String unitId) {
        return oaRepository.findByUnitId(unitId);
    }

    @GetMapping("/oas/{oaId}/contents")
    public List<ContentEntity> getPublishedContents(@PathVariable String oaId) {
        return contentRepository.findByOaIdAndStatus(oaId, ContentStatus.PUBLICADO);
    }

    @GetMapping("/subjects/{subjectId}/published-tests")
    public List<SubjectTestEntity> getPublishedTests(@PathVariable String subjectId) {
        return testRepository.findBySubjectIdAndIsPublishedTrue(subjectId);
    }

    @PostMapping("/reports")
    public PedagogicalReportEntity createReport(@RequestBody PedagogicalReportEntity report) {
        return reportRepository.save(report);
    }

    // UTP: listar y autorizar/publicar contenidos
    @GetMapping("/utp/contents")
    public List<ContentEntity> getAllContentsForUtp() {
        return contentRepository.findAll();
    }

    @PatchMapping("/utp/contents/{contentId}/status")
    public ResponseEntity<ContentEntity> updateContentStatus(
            @PathVariable String contentId,
            @RequestBody Map<String, String> body
    ) {
        return contentRepository.findById(contentId)
                .map(content -> {
                    content.setStatus(ContentStatus.valueOf(body.get("status")));
                    return ResponseEntity.ok(contentRepository.save(content));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}