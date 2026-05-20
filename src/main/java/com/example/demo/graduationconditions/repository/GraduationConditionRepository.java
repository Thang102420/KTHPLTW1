package com.example.demo.graduationconditions.repository;

import com.example.demo.graduationconditions.model.entity.GraduationCondition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GraduationConditionRepository extends JpaRepository<GraduationCondition, UUID> {
    List<GraduationCondition> findByAppliedCohortContainingIgnoreCase(String appliedCohort);

    List<GraduationCondition> findByProgramId(UUID programId);
}
