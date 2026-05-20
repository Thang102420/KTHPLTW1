package com.example.demo.graduationconditions.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "graduation_conditions")
public class GraduationCondition {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UNIQUEIDENTIFIER", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "program_id", columnDefinition = "UNIQUEIDENTIFIER")
    private UUID programId;

    @Column(name = "khoa", length = 100)
    @NotNull(message = "Khoa không được để trống")
    @Size(max = 100, message = "Khoa không quá 100 ký tự")
    private String khoa;

    @Column(name = "applied_cohort", length = 10)
    @NotNull(message = "Khóa học không được để trống")
    @Size(min = 2, max = 10, message = "Khóa học phải từ 2 đến 10 ký tự")
    private String appliedCohort;

    @Column(name = "min_total_credits")
    @NotNull(message = "Số tín chỉ tối thiểu không được để trống")
    @Min(value = 1, message = "Số tín chỉ tối thiểu phải lớn hơn 0")
    private Integer minTotalCredits;

    @Column(name = "min_gpa", precision = 3, scale = 2)
    @NotNull(message = "GPA tối thiểu không được để trống")
    @DecimalMin(value = "0.0", message = "GPA tối thiểu phải từ 0.0")
    @DecimalMax(value = "4.0", message = "GPA tối thiểu phải không quá 4.0")
    private BigDecimal minGpa;

    @Column(name = "max_failed_credits")
    @NotNull(message = "Tín chỉ nợ tối đa không được để trống")
    @Min(value = 0, message = "Tín chỉ nợ tối đa phải không âm")
    private Integer maxFailedCredits;

    @Column(name = "yeu_cau_tieng_anh")
    private Boolean yeuCauTiengAnh;

    @Column(name = "yeu_cau_tin_hoc")
    private Boolean yeuCauTinHoc;

    @Column(name = "dao_duc_tot")
    private Boolean daoDucTot;

    @Column(name = "english_requirement", length = 100)
    @Size(max = 100, message = "Yêu cầu Tiếng Anh không quá 100 ký tự")
    private String englishRequirement;

    @Column(name = "it_requirement", length = 100)
    @Size(max = 100, message = "Yêu cầu Tin học không quá 100 ký tự")
    private String itRequirement;

    @Column(name = "conduct_required", length = 50)
    @Size(max = 50, message = "Yêu cầu đạo đức không quá 50 ký tự")
    private String conductRequired;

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

    public UUID getProgramId() {
        return programId;
    }

    public void setProgramId(UUID programId) {
        this.programId = programId;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    public String getAppliedCohort() {
        return appliedCohort;
    }

    public void setAppliedCohort(String appliedCohort) {
        this.appliedCohort = appliedCohort;
    }

    public Integer getMinTotalCredits() {
        return minTotalCredits;
    }

    public void setMinTotalCredits(Integer minTotalCredits) {
        this.minTotalCredits = minTotalCredits;
    }

    public BigDecimal getMinGpa() {
        return minGpa;
    }

    public void setMinGpa(BigDecimal minGpa) {
        this.minGpa = minGpa;
    }

    public Integer getMaxFailedCredits() {
        return maxFailedCredits;
    }

    public void setMaxFailedCredits(Integer maxFailedCredits) {
        this.maxFailedCredits = maxFailedCredits;
    }

    public Boolean getYeuCauTiengAnh() {
        return yeuCauTiengAnh;
    }

    public void setYeuCauTiengAnh(Boolean yeuCauTiengAnh) {
        this.yeuCauTiengAnh = yeuCauTiengAnh;
    }

    public Boolean getYeuCauTinHoc() {
        return yeuCauTinHoc;
    }

    public void setYeuCauTinHoc(Boolean yeuCauTinHoc) {
        this.yeuCauTinHoc = yeuCauTinHoc;
    }

    public Boolean getDaoDucTot() {
        return daoDucTot;
    }

    public void setDaoDucTot(Boolean daoDucTot) {
        this.daoDucTot = daoDucTot;
    }

    public String getEnglishRequirement() {
        return englishRequirement;
    }

    public void setEnglishRequirement(String englishRequirement) {
        this.englishRequirement = englishRequirement;
    }

    public String getItRequirement() {
        return itRequirement;
    }

    public void setItRequirement(String itRequirement) {
        this.itRequirement = itRequirement;
    }

    public String getConductRequired() {
        return conductRequired;
    }

    public void setConductRequired(String conductRequired) {
        this.conductRequired = conductRequired;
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
