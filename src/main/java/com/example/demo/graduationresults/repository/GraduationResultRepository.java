package com.example.demo.graduationresults.repository;

import com.example.demo.graduationresults.model.entity.GraduationResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GraduationResultRepository extends JpaRepository<GraduationResult, UUID> {
    List<GraduationResult> findByResult(Byte result);

    List<GraduationResult> findByStudentId(UUID studentId);

    List<GraduationResult> findByConditionId(UUID conditionId);
}
