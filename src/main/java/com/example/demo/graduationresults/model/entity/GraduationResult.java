package com.example.demo.graduationresults.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "graduation_results")
public class GraduationResult {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UNIQUEIDENTIFIER", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "student_id", columnDefinition = "UNIQUEIDENTIFIER")
    @NotNull(message = "Mã sinh viên không được để trống")
    private UUID studentId;

    @Column(name = "condition_id", columnDefinition = "UNIQUEIDENTIFIER")
    @NotNull(message = "Điều kiện xét không được để trống")
    private UUID conditionId;

    @Column(name = "gpa", precision = 3, scale = 2)
    @NotNull(message = "GPA không được để trống")
    @DecimalMin(value = "0.0", message = "GPA phải từ 0.0")
    @DecimalMax(value = "4.0", message = "GPA phải không quá 4.0")
    private BigDecimal gpa;

    @Column(name = "total_credits")
    @NotNull(message = "Tổng tín chỉ không được để trống")
    @Min(value = 1, message = "Tổng tín chỉ phải lớn hơn 0")
    private Integer totalCredits;

    @Column(name = "failed_credits")
    @NotNull(message = "Tín chỉ nợ không được để trống")
    @Min(value = 0, message = "Tín chỉ nợ phải không âm")
    private Integer failedCredits;

    /**
     * Kết quả xét (TINYINT). Cột DB là {@code outcome} — tránh từ khóa {@code result} của SQL Server.
     * JSON API vẫn dùng tên {@code result} qua getter/setter.
     */
    @Column(name = "outcome", columnDefinition = "TINYINT")
    @NotNull(message = "Kết quả không được để trống")
    private Byte result;

    /** Xếp loại tốt nghiệp (TINYINT). */
    @Column(name = "classification", columnDefinition = "TINYINT")
    @NotNull(message = "Xếp loại không được để trống")
    private Byte classification;

    @Column(name = "decision_date")
    private LocalDate decisionDate;

    @Column(name = "reviewer", columnDefinition = "UNIQUEIDENTIFIER")
    private UUID reviewer;

    @Column(name = "note", columnDefinition = "NVARCHAR(MAX)")
    private String note;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by", columnDefinition = "UNIQUEIDENTIFIER")
    private UUID createdBy;

    @Column(name = "updated_by", columnDefinition = "UNIQUEIDENTIFIER")
    private UUID updatedBy;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by", columnDefinition = "UNIQUEIDENTIFIER")
    private UUID deletedBy;

    @Column(name = "is_active")
    private Boolean isActive;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getStudentId() {
        return studentId;
    }

    public void setStudentId(UUID studentId) {
        this.studentId = studentId;
    }

    public UUID getConditionId() {
        return conditionId;
    }

    public void setConditionId(UUID conditionId) {
        this.conditionId = conditionId;
    }

    public BigDecimal getGpa() {
        return gpa;
    }

    public void setGpa(BigDecimal gpa) {
        this.gpa = gpa;
    }

    public Integer getTotalCredits() {
        return totalCredits;
    }

    public void setTotalCredits(Integer totalCredits) {
        this.totalCredits = totalCredits;
    }

    public Integer getFailedCredits() {
        return failedCredits;
    }

    public void setFailedCredits(Integer failedCredits) {
        this.failedCredits = failedCredits;
    }

    public Byte getResult() {
        return result;
    }

    public void setResult(Byte result) {
        this.result = result;
    }

    public Byte getClassification() {
        return classification;
    }

    public void setClassification(Byte classification) {
        this.classification = classification;
    }

    public LocalDate getDecisionDate() {
        return decisionDate;
    }

    public void setDecisionDate(LocalDate decisionDate) {
        this.decisionDate = decisionDate;
    }

    public UUID getReviewer() {
        return reviewer;
    }

    public void setReviewer(UUID reviewer) {
        this.reviewer = reviewer;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UUID getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UUID createdBy) {
        this.createdBy = createdBy;
    }

    public UUID getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(UUID updatedBy) {
        this.updatedBy = updatedBy;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public UUID getDeletedBy() {
        return deletedBy;
    }

    public void setDeletedBy(UUID deletedBy) {
        this.deletedBy = deletedBy;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
