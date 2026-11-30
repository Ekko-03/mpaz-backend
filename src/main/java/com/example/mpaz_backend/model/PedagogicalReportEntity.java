package com.example.mpaz_backend.model;

import com.example.mpaz_backend.model.enums.ReportStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "pedagogical_reports")
public class PedagogicalReportEntity {

    @Id
    private String id;
    private String studentId;
    private String studentFictionalName;
    private String subjectTitle;
    private String oaCode;
    private int scorePercentage;
    private int correctCount;
    private int totalCount;

    @Column(length = 1000)
    private String strengthsSummary;

    @Column(length = 1000)
    private String reinforcementSummary;

    private String dateFormatted;
    private String teacherResponsible;

    @Enumerated(EnumType.STRING)
    private ReportStatus status;

    public PedagogicalReportEntity() {}

    public PedagogicalReportEntity(
            String id, String studentId, String studentFictionalName, String subjectTitle,
            String oaCode, int scorePercentage, int correctCount, int totalCount,
            String strengthsSummary, String reinforcementSummary, String dateFormatted,
            String teacherResponsible, ReportStatus status
    ) {
        this.id = id;
        this.studentId = studentId;
        this.studentFictionalName = studentFictionalName;
        this.subjectTitle = subjectTitle;
        this.oaCode = oaCode;
        this.scorePercentage = scorePercentage;
        this.correctCount = correctCount;
        this.totalCount = totalCount;
        this.strengthsSummary = strengthsSummary;
        this.reinforcementSummary = reinforcementSummary;
        this.dateFormatted = dateFormatted;
        this.teacherResponsible = teacherResponsible;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getStudentFictionalName() { return studentFictionalName; }
    public void setStudentFictionalName(String studentFictionalName) { this.studentFictionalName = studentFictionalName; }
    public String getSubjectTitle() { return subjectTitle; }
    public void setSubjectTitle(String subjectTitle) { this.subjectTitle = subjectTitle; }
    public String getOaCode() { return oaCode; }
    public void setOaCode(String oaCode) { this.oaCode = oaCode; }
    public int getScorePercentage() { return scorePercentage; }
    public void setScorePercentage(int scorePercentage) { this.scorePercentage = scorePercentage; }
    public int getCorrectCount() { return correctCount; }
    public void setCorrectCount(int correctCount) { this.correctCount = correctCount; }
    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }
    public String getStrengthsSummary() { return strengthsSummary; }
    public void setStrengthsSummary(String strengthsSummary) { this.strengthsSummary = strengthsSummary; }
    public String getReinforcementSummary() { return reinforcementSummary; }
    public void setReinforcementSummary(String reinforcementSummary) { this.reinforcementSummary = reinforcementSummary; }
    public String getDateFormatted() { return dateFormatted; }
    public void setDateFormatted(String dateFormatted) { this.dateFormatted = dateFormatted; }
    public String getTeacherResponsible() { return teacherResponsible; }
    public void setTeacherResponsible(String teacherResponsible) { this.teacherResponsible = teacherResponsible; }
    public ReportStatus getStatus() { return status; }
    public void setStatus(ReportStatus status) { this.status = status; }
}