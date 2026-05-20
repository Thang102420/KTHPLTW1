-- Update graduation_results to use actual student IDs from students table
-- This migration fixes the placeholder UUIDs with real student IDs

-- Get actual student IDs from students table
DECLARE @student_ids TABLE (id UNIQUEIDENTIFIER);
INSERT INTO @student_ids
SELECT TOP 14 id FROM students WHERE is_active = 1 ORDER BY created_at;

-- Update existing graduation results with actual student IDs
-- For CNTT faculty (K22) - 7 records
DECLARE @cnt_condition_id UNIQUEIDENTIFIER;
SELECT TOP 1 @cnt_condition_id = id FROM graduation_conditions WHERE khoa = N'Công nghệ thông tin' AND applied_cohort = 'K22';

IF @cnt_condition_id IS NOT NULL
BEGIN
    UPDATE gr
    SET gr.student_id = s.id
    FROM graduation_results gr
    INNER JOIN (
        SELECT id, ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) as s_index
        FROM @student_ids
    ) s ON s.s_index BETWEEN 1 AND 7
    WHERE gr.condition_id = @cnt_condition_id
    AND gr.student_id LIKE '00000000-0000-0000-0000-0000000000%'
    AND gr.student_id IN (
        '00000000-0000-0000-0000-000000000001',
        '00000000-0000-0000-0000-000000000002',
        '00000000-0000-0000-0000-000000000003',
        '00000000-0000-0000-0000-000000000004',
        '00000000-0000-0000-0000-000000000005',
        '00000000-0000-0000-0000-000000000006',
        '00000000-0000-0000-0000-000000000007'
    )
    AND ROW_NUMBER() OVER (ORDER BY gr.created_at) <= 7;
END

-- For Kinh tế faculty (K22) - 4 records
DECLARE @kt_condition_id UNIQUEIDENTIFIER;
SELECT TOP 1 @kt_condition_id = id FROM graduation_conditions WHERE khoa = N'Kinh tế' AND applied_cohort = 'K22';

IF @kt_condition_id IS NOT NULL
BEGIN
    UPDATE gr
    SET gr.student_id = s.id
    FROM graduation_results gr
    INNER JOIN (
        SELECT id, ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) as s_index
        FROM @student_ids
    ) s ON s.s_index BETWEEN 8 AND 11
    WHERE gr.condition_id = @kt_condition_id
    AND gr.student_id LIKE '00000000-0000-0000-0000-0000000000%'
    AND gr.student_id IN (
        '00000000-0000-0000-0000-000000000008',
        '00000000-0000-0000-0000-000000000009',
        '00000000-0000-0000-0000-000000000010',
        '00000000-0000-0000-0000-000000000011'
    )
    AND ROW_NUMBER() OVER (ORDER BY gr.created_at) <= 4;
END

-- For Ngôn ngữ Anh faculty (K22) - 3 records
DECLARE @na_condition_id UNIQUEIDENTIFIER;
SELECT TOP 1 @na_condition_id = id FROM graduation_conditions WHERE khoa = N'Ngôn ngữ Anh' AND applied_cohort = 'K22';

IF @na_condition_id IS NOT NULL
BEGIN
    UPDATE gr
    SET gr.student_id = s.id
    FROM graduation_results gr
    INNER JOIN (
        SELECT id, ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) as s_index
        FROM @student_ids
    ) s ON s.s_index BETWEEN 12 AND 14
    WHERE gr.condition_id = @na_condition_id
    AND gr.student_id LIKE '00000000-0000-0000-0000-0000000000%'
    AND gr.student_id IN (
        '00000000-0000-0000-0000-000000000012',
        '00000000-0000-0000-0000-000000000013',
        '00000000-0000-0000-0000-000000000014'
    )
    AND ROW_NUMBER() OVER (ORDER BY gr.created_at) <= 3;
END