package com.example.demo.graduationresults.service;

import com.example.demo.graduationconditions.model.entity.GraduationCondition;
import com.example.demo.graduationconditions.repository.GraduationConditionRepository;
import com.example.demo.graduationresults.model.dto.GraduationResultView;
import com.example.demo.graduationresults.model.entity.GraduationResult;
import com.example.demo.graduationresults.repository.GraduationResultRepository;
import com.example.demo.students.model.entity.Student;
import com.example.demo.students.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class GraduationResultService {
    private final GraduationResultRepository repo;
    private final StudentRepository studentRepository;
    private final GraduationConditionRepository conditionRepository;

    public GraduationResultService(GraduationResultRepository repo, 
                                    StudentRepository studentRepository,
                                    GraduationConditionRepository conditionRepository) {
        this.repo = repo;
        this.studentRepository = studentRepository;
        this.conditionRepository = conditionRepository;
    }

    @Transactional(readOnly = true)
    public Page<GraduationResult> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public List<GraduationResult> getAll() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public List<GraduationResultView> getAllViews() {
        return toViews(repo.findAll());
    }

    @Transactional(readOnly = true)
    public List<GraduationResultView> searchByResultViews(Byte result) {
        return toViews(repo.findByResult(result));
    }

    @Transactional(readOnly = true)
    public List<GraduationResultView> findByStudentIdViews(UUID studentId) {
        return toViews(repo.findByStudentId(studentId));
    }

    @Transactional(readOnly = true)
    public List<GraduationResultView> findByStudentCodeViews(String studentCode) {
        Student student = studentRepository.findByCodeIgnoreCase(studentCode.trim()).orElse(null);
        if (student == null) {
            throw new IllegalArgumentException("Không tìm thấy sinh viên với mã: " + studentCode);
        }
        return toViews(repo.findByStudentId(student.getId()));
    }

    @Transactional(readOnly = true)
    public List<GraduationResultView> searchViews(Byte result, String studentCode, UUID studentId) {
        if (studentCode != null && !studentCode.isBlank()) {
            return findByStudentCodeViews(studentCode);
        }
        if (studentId != null) {
            return findByStudentIdViews(studentId);
        }
        if (result != null) {
            return searchByResultViews(result);
        }
        return getAllViews();
    }

    private List<GraduationResultView> toViews(List<GraduationResult> results) {
        Map<UUID, Student> students = studentRepository.findAll().stream()
                .collect(Collectors.toMap(Student::getId, Function.identity(), (a, b) -> a));
        Map<UUID, GraduationCondition> conditions = conditionRepository.findAll().stream()
                .collect(Collectors.toMap(GraduationCondition::getId, Function.identity(), (a, b) -> a));

        List<GraduationResultView> views = new ArrayList<>();
        for (GraduationResult r : results) {
            views.add(toView(r, students.get(r.getStudentId()), conditions.get(r.getConditionId())));
        }
        return views;
    }

    private GraduationResultView toView(GraduationResult r, Student student, GraduationCondition condition) {
        GraduationResultView v = new GraduationResultView();
        v.setId(r.getId());
        v.setStudentId(r.getStudentId());
        v.setConditionId(r.getConditionId());
        v.setGpa(r.getGpa());
        v.setTotalCredits(r.getTotalCredits());
        v.setFailedCredits(r.getFailedCredits());
        v.setResult(r.getResult());
        v.setClassification(r.getClassification());
        v.setDecisionDate(r.getDecisionDate());
        v.setReviewer(r.getReviewer());
        v.setNote(r.getNote());
        v.setCreatedAt(r.getCreatedAt());
        v.setUpdatedAt(r.getUpdatedAt());
        v.setIsActive(r.getIsActive());

        if (student != null) {
            v.setStudentCode(student.getCode());
            v.setStudentName(student.getFullname());
        }
        if (condition != null) {
            v.setKhoa(condition.getKhoa());
            v.setAppliedCohort(condition.getAppliedCohort());
            v.setConditionLabel(condition.getKhoa() + " / " + condition.getAppliedCohort());
        }
        return v;
    }

    @Transactional(readOnly = true)
    public GraduationResult getById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public GraduationResult create(GraduationResult result) {
        LocalDateTime now = LocalDateTime.now();
        if (result.getCreatedAt() == null) {
            result.setCreatedAt(now);
        }
        if (result.getUpdatedAt() == null) {
            result.setUpdatedAt(now);
        }
        return repo.save(result);
    }

    @Transactional
    public GraduationResult update(UUID id, GraduationResult result) {
        GraduationResult old = getById(id);
        if (old == null) {
            return null;
        }

        old.setStudentId(result.getStudentId());
        old.setConditionId(result.getConditionId());
        old.setGpa(result.getGpa());
        old.setTotalCredits(result.getTotalCredits());
        old.setFailedCredits(result.getFailedCredits());
        old.setResult(result.getResult());
        old.setClassification(result.getClassification());
        old.setDecisionDate(result.getDecisionDate());
        old.setReviewer(result.getReviewer());
        old.setNote(result.getNote());
        old.setUpdatedBy(result.getUpdatedBy());
        old.setDeletedAt(result.getDeletedAt());
        old.setDeletedBy(result.getDeletedBy());
        old.setIsActive(result.getIsActive());
        old.setUpdatedAt(LocalDateTime.now());

        return repo.save(old);
    }

    @Transactional
    public void delete(UUID id) {
        repo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<GraduationResult> searchByResult(Byte result) {
        return repo.findByResult(result);
    }

    @Transactional(readOnly = true)
    public List<GraduationResult> findByStudentId(UUID studentId) {
        return repo.findByStudentId(studentId);
    }

    @Transactional(readOnly = true)
    public List<GraduationResult> findByConditionId(UUID conditionId) {
        return repo.findByConditionId(conditionId);
    }

    /**
     * Auto-graduation evaluation for a student
     * Rules:
     * - If totalCredits < minTotalCredits => Không đạt
     * - If gpa < minGpa => Không đạt
     * - If failedCredits > maxFailedCredits => Không đạt
     * - If thiếu tiếng Anh (yeuCauTiengAnh = true but student doesn't have) => Không đạt
     * - If thiếu tin học (yeuCauTinHoc = true but student doesn't have) => Không đạt
     * - If đạo đức không đạt (daoDucTot = true but student doesn't have) => Không đạt
     * - else => Đạt
     * 
     * Classification:
     * - GPA >= 3.6 => Xuất sắc (1)
     * - GPA >= 3.2 => Giỏi (2)
     * - GPA >= 2.5 => Khá (3)
     * - else => Trung bình (4)
     */
    @Transactional
    public GraduationResult runGraduation(UUID studentId, UUID conditionId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        if (student == null) {
            throw new IllegalArgumentException("Student not found with id: " + studentId);
        }

        GraduationCondition condition = conditionRepository.findById(conditionId).orElse(null);
        if (condition == null) {
            throw new IllegalArgumentException("Graduation condition not found with id: " + conditionId);
        }

        // Create new graduation result
        GraduationResult result = new GraduationResult();
        result.setStudentId(studentId);
        result.setConditionId(conditionId);
        result.setDecisionDate(LocalDate.now());
        result.setCreatedAt(LocalDateTime.now());
        result.setUpdatedAt(LocalDateTime.now());
        result.setIsActive(true);

        // TODO: Get actual student data from student entity
        // For now, using placeholder values - these should come from student's academic records
        BigDecimal studentGpa = new BigDecimal("3.5"); // Should come from student's grades
        Integer totalCredits = 120; // Should come from student's completed courses
        Integer failedCredits = 2; // Should come from student's failed courses
        Boolean hasEnglishCert = true; // Should come from student's certificates
        Boolean hasItCert = true; // Should come from student's certificates
        Boolean hasGoodConduct = true; // Should come from student's conduct records

        result.setGpa(studentGpa);
        result.setTotalCredits(totalCredits);
        result.setFailedCredits(failedCredits);

        // Apply graduation rules
        boolean passed = true;
        
        // Rule 1: Total credits check
        if (totalCredits < condition.getMinTotalCredits()) {
            passed = false;
            result.setNote("Số tín chỉ không đủ (" + totalCredits + " < " + condition.getMinTotalCredits() + ")");
        }
        
        // Rule 2: GPA check
        if (passed && studentGpa.compareTo(condition.getMinGpa()) < 0) {
            passed = false;
            result.setNote("GPA không đạt (" + studentGpa + " < " + condition.getMinGpa() + ")");
        }
        
        // Rule 3: Failed credits check
        if (passed && failedCredits > condition.getMaxFailedCredits()) {
            passed = false;
            result.setNote("Tín chỉ nợ quá mức (" + failedCredits + " > " + condition.getMaxFailedCredits() + ")");
        }
        
        // Rule 4: English requirement
        if (passed && Boolean.TRUE.equals(condition.getYeuCauTiengAnh()) && !Boolean.TRUE.equals(hasEnglishCert)) {
            passed = false;
            result.setNote("Thiếu chứng chỉ Tiếng Anh");
        }
        
        // Rule 5: IT requirement
        if (passed && Boolean.TRUE.equals(condition.getYeuCauTinHoc()) && !Boolean.TRUE.equals(hasItCert)) {
            passed = false;
            result.setNote("Thiếu chứng chỉ Tin học");
        }
        
        // Rule 6: Conduct requirement
        if (passed && Boolean.TRUE.equals(condition.getDaoDucTot()) && !Boolean.TRUE.equals(hasGoodConduct)) {
            passed = false;
            result.setNote("Đạo đức không đạt");
        }

        // Set result (1 = Đạt, 0 = Không đạt)
        result.setResult(passed ? (byte) 1 : (byte) 0);

        // Calculate classification based on GPA
        if (studentGpa.compareTo(new BigDecimal("3.6")) >= 0) {
            result.setClassification((byte) 1); // Xuất sắc
        } else if (studentGpa.compareTo(new BigDecimal("3.2")) >= 0) {
            result.setClassification((byte) 2); // Giỏi
        } else if (studentGpa.compareTo(new BigDecimal("2.5")) >= 0) {
            result.setClassification((byte) 3); // Khá
        } else {
            result.setClassification((byte) 4); // Trung bình
        }

        // If not passed, set note if not already set
        if (!passed && result.getNote() == null) {
            result.setNote("Không đáp ứng điều kiện xét tốt nghiệp");
        } else if (passed) {
            result.setNote("Đáp ứng đủ điều kiện xét tốt nghiệp");
        }

        return repo.save(result);
    }

    /**
     * Find graduation condition by student's cohort/khoa
     */
    @Transactional(readOnly = true)
    public GraduationCondition findConditionByStudentCohort(String cohort) {
        List<GraduationCondition> conditions = conditionRepository.findByAppliedCohortContainingIgnoreCase(cohort);
        return conditions.isEmpty() ? null : conditions.get(0);
    }
}
