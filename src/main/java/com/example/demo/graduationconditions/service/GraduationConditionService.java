package com.example.demo.graduationconditions.service;

import com.example.demo.graduationconditions.model.entity.GraduationCondition;
import com.example.demo.graduationconditions.repository.GraduationConditionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class GraduationConditionService {
    private final GraduationConditionRepository repo;

    public GraduationConditionService(GraduationConditionRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public Page<GraduationCondition> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public List<GraduationCondition> getAll() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public GraduationCondition getById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public GraduationCondition create(GraduationCondition condition) {
        LocalDateTime now = LocalDateTime.now();
        if (condition.getCreatedAt() == null) {
            condition.setCreatedAt(now);
        }
        if (condition.getUpdatedAt() == null) {
            condition.setUpdatedAt(now);
        }
        if (condition.getIsActive() == null) {
            condition.setIsActive(true);
        }
        return repo.save(condition);
    }

    @Transactional
    public GraduationCondition update(UUID id, GraduationCondition condition) {
        GraduationCondition old = getById(id);
        if (old == null) {
            return null;
        }

        old.setProgramId(condition.getProgramId());
        old.setKhoa(condition.getKhoa());
        old.setAppliedCohort(condition.getAppliedCohort());
        old.setMinTotalCredits(condition.getMinTotalCredits());
        old.setMinGpa(condition.getMinGpa());
        old.setMaxFailedCredits(condition.getMaxFailedCredits());
        old.setYeuCauTiengAnh(condition.getYeuCauTiengAnh());
        old.setYeuCauTinHoc(condition.getYeuCauTinHoc());
        old.setDaoDucTot(condition.getDaoDucTot());
        old.setEnglishRequirement(condition.getEnglishRequirement());
        old.setItRequirement(condition.getItRequirement());
        old.setConductRequired(condition.getConductRequired());
        old.setNote(condition.getNote());
        old.setUpdatedBy(condition.getUpdatedBy());
        old.setDeletedAt(condition.getDeletedAt());
        old.setDeletedBy(condition.getDeletedBy());
        old.setIsActive(condition.getIsActive());
        old.setUpdatedAt(LocalDateTime.now());

        return repo.save(old);
    }

    @Transactional
    public void delete(UUID id) {
        repo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<GraduationCondition> searchByCohort(String appliedCohort) {
        return repo.findByAppliedCohortContainingIgnoreCase(appliedCohort);
    }

    @Transactional(readOnly = true)
    public List<GraduationCondition> findByProgramId(UUID programId) {
        return repo.findByProgramId(programId);
    }
}
