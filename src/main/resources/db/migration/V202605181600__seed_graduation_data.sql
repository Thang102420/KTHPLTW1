-- Seed data (chi chay khi bang trong — tranh trung voi testtq.sql da import)
IF NOT EXISTS (SELECT 1 FROM dbo.graduation_conditions)
BEGIN

INSERT INTO graduation_conditions (id, program_id, khoa, applied_cohort, min_total_credits, min_gpa, max_failed_credits, yeu_cau_tieng_anh, yeu_cau_tin_hoc, dao_duc_tot, english_requirement, it_requirement, conduct_required, note, created_at, updated_at, is_active)
VALUES 
    -- Công nghệ thông tin - K22
    (NEWID(), NULL, N'Công nghệ thông tin', 'K22', 120, 2.50, 5, 1, 1, 1, 'TOEIC 450+', 'MOS', N'Khá trở lên', N'Điều kiện xét tốt nghiệp ngành CNTT khóa K22', GETDATE(), GETDATE(), 1),
    
    -- Công nghệ thông tin - K23
    (NEWID(), NULL, N'Công nghệ thông tin', 'K23', 120, 2.50, 5, 1, 1, 1, 'TOEIC 450+', 'MOS', N'Khá trở lên', N'Điều kiện xét tốt nghiệp ngành CNTT khóa K23', GETDATE(), GETDATE(), 1),
    
    -- Kinh tế - K22
    (NEWID(), NULL, N'Kinh tế', 'K22', 115, 2.00, 8, 1, 0, 1, 'TOEIC 400+', NULL, N'Khá trở lên', N'Điều kiện xét tốt nghiệp ngành Kinh tế khóa K22', GETDATE(), GETDATE(), 1),
    
    -- Kinh tế - K23
    (NEWID(), NULL, N'Kinh tế', 'K23', 115, 2.00, 8, 1, 0, 1, 'TOEIC 400+', NULL, N'Khá trở lên', N'Điều kiện xét tốt nghiệp ngành Kinh tế khóa K23', GETDATE(), GETDATE(), 1),
    
    -- Ngôn ngữ Anh - K22
    (NEWID(), NULL, N'Ngôn ngữ Anh', 'K22', 125, 2.50, 3, 1, 0, 1, 'IELTS 6.0+', NULL, N'Khá trở lên', N'Điều kiện xét tốt nghiệp ngành Ngôn ngữ Anh khóa K22', GETDATE(), GETDATE(), 1),
    
    -- Ngôn ngữ Anh - K23
    (NEWID(), NULL, N'Ngôn ngữ Anh', 'K23', 125, 2.50, 3, 1, 0, 1, 'IELTS 6.0+', NULL, N'Khá trở lên', N'Điều kiện xét tốt nghiệp ngành Ngôn ngữ Anh khóa K23', GETDATE(), GETDATE(), 1);

-- Get the condition IDs for seeding results
DECLARE @cnt_condition_id UNIQUEIDENTIFIER;
DECLARE @kt_condition_id UNIQUEIDENTIFIER;
DECLARE @na_condition_id UNIQUEIDENTIFIER;

SELECT TOP 1 @cnt_condition_id = id FROM graduation_conditions WHERE khoa = N'Công nghệ thông tin' AND applied_cohort = 'K22';
SELECT TOP 1 @kt_condition_id = id FROM graduation_conditions WHERE khoa = N'Kinh tế' AND applied_cohort = 'K22';
SELECT TOP 1 @na_condition_id = id FROM graduation_conditions WHERE khoa = N'Ngôn ngữ Anh' AND applied_cohort = 'K22';

-- Get actual student IDs from students table
DECLARE @student_ids TABLE (id UNIQUEIDENTIFIER);
INSERT INTO @student_ids
SELECT TOP 14 id FROM students WHERE is_active = 1 ORDER BY created_at;

-- Graduation Results (sample data)
-- Using actual student IDs from the students table

INSERT INTO graduation_results (id, student_id, condition_id, gpa, total_credits, failed_credits, outcome, classification, decision_date, reviewer, note, created_at, updated_at, is_active)
SELECT 
    NEWID(),
    s.id,
    @cnt_condition_id,
    CASE s_index
        WHEN 1 THEN 3.75
        WHEN 2 THEN 3.50
        WHEN 3 THEN 3.20
        WHEN 4 THEN 2.80
        WHEN 5 THEN 2.30
        WHEN 6 THEN 2.40
        WHEN 7 THEN 3.00
        ELSE 3.00
    END,
    CASE s_index
        WHEN 1 THEN 120
        WHEN 2 THEN 120
        WHEN 3 THEN 122
        WHEN 4 THEN 120
        WHEN 5 THEN 115
        WHEN 6 THEN 120
        WHEN 7 THEN 120
        ELSE 120
    END,
    CASE s_index
        WHEN 1 THEN 0
        WHEN 2 THEN 2
        WHEN 3 THEN 1
        WHEN 4 THEN 3
        WHEN 5 THEN 0
        WHEN 6 THEN 0
        WHEN 7 THEN 8
        ELSE 0
    END,
    CASE s_index
        WHEN 5 THEN 0
        WHEN 6 THEN 0
        WHEN 7 THEN 0
        ELSE 1
    END,
    CASE s_index
        WHEN 1 THEN 1
        WHEN 2 THEN 2
        WHEN 3 THEN 2
        WHEN 4 THEN 3
        WHEN 5 THEN 4
        WHEN 6 THEN 4
        WHEN 7 THEN 3
        ELSE 2
    END,
    '2024-06-15',
    NULL,
    CASE s_index
        WHEN 5 THEN N'Số tín chỉ không đủ (115 < 120)'
        WHEN 6 THEN N'GPA không đạt (2.40 < 2.50)'
        WHEN 7 THEN N'Tín chỉ nợ quá mức (8 > 5)'
        ELSE N'Đáp ứng đủ điều kiện xét tốt nghiệp'
    END,
    GETDATE(),
    GETDATE(),
    1
FROM (
    SELECT id, ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) as s_index
    FROM @student_ids
    WHERE id IN (SELECT TOP 7 id FROM @student_ids)
) s
WHERE s_index <= 7;

-- Add more results for Kinh tế faculty
INSERT INTO graduation_results (id, student_id, condition_id, gpa, total_credits, failed_credits, outcome, classification, decision_date, reviewer, note, created_at, updated_at, is_active)
SELECT 
    NEWID(),
    s.id,
    @kt_condition_id,
    CASE s_index
        WHEN 1 THEN 3.60
        WHEN 2 THEN 3.30
        WHEN 3 THEN 2.60
        WHEN 4 THEN 1.90
        ELSE 3.00
    END,
    CASE s_index
        WHEN 1 THEN 115
        WHEN 2 THEN 118
        WHEN 3 THEN 115
        WHEN 4 THEN 115
        ELSE 115
    END,
    CASE s_index
        WHEN 1 THEN 0
        WHEN 2 THEN 5
        WHEN 3 THEN 6
        WHEN 4 THEN 0
        ELSE 0
    END,
    CASE s_index
        WHEN 4 THEN 0
        ELSE 1
    END,
    CASE s_index
        WHEN 1 THEN 1
        WHEN 2 THEN 2
        WHEN 3 THEN 3
        WHEN 4 THEN 4
        ELSE 2
    END,
    '2024-06-15',
    NULL,
    CASE s_index
        WHEN 4 THEN N'GPA không đạt (1.90 < 2.00)'
        ELSE N'Đáp ứng đủ điều kiện xét tốt nghiệp'
    END,
    GETDATE(),
    GETDATE(),
    1
FROM (
    SELECT id, ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) as s_index
    FROM @student_ids
    WHERE id IN (SELECT TOP 4 id FROM @student_ids ORDER BY id OFFSET 7 ROWS)
) s
WHERE s_index <= 4;

-- Add more results for Ngôn ngữ Anh faculty
INSERT INTO graduation_results (id, student_id, condition_id, gpa, total_credits, failed_credits, outcome, classification, decision_date, reviewer, note, created_at, updated_at, is_active)
SELECT 
    NEWID(),
    s.id,
    @na_condition_id,
    CASE s_index
        WHEN 1 THEN 3.80
        WHEN 2 THEN 3.40
        WHEN 3 THEN 3.20
        ELSE 3.00
    END,
    CASE s_index
        WHEN 1 THEN 125
        WHEN 2 THEN 126
        WHEN 3 THEN 120
        ELSE 125
    END,
    CASE s_index
        WHEN 1 THEN 0
        WHEN 2 THEN 1
        WHEN 3 THEN 0
        ELSE 0
    END,
    CASE s_index
        WHEN 3 THEN 0
        ELSE 1
    END,
    CASE s_index
        WHEN 1 THEN 1
        WHEN 2 THEN 2
        WHEN 3 THEN 2
        ELSE 2
    END,
    '2024-06-15',
    NULL,
    CASE s_index
        WHEN 3 THEN N'Số tín chỉ không đủ (120 < 125)'
        ELSE N'Đáp ứng đủ điều kiện xét tốt nghiệp'
    END,
    GETDATE(),
    GETDATE(),
    1
FROM (
    SELECT id, ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) as s_index
    FROM @student_ids
    WHERE id IN (SELECT TOP 3 id FROM @student_ids ORDER BY id OFFSET 11 ROWS)
) s
WHERE s_index <= 3;

END;
