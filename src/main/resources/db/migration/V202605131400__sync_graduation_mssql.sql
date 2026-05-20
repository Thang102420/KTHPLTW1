/*
 * Dong bo bang graduation_conditions / graduation_results voi entity JPA (schema moi).
 * Chay idempotent: lan sau cac IF COL_LENGTH bo qua neu da dung schema.
 */

/* ===================== graduation_conditions ===================== */
IF OBJECT_ID(N'dbo.graduation_conditions', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.graduation_conditions (
        id UNIQUEIDENTIFIER NOT NULL CONSTRAINT PK_graduation_conditions PRIMARY KEY,
        program_id UNIQUEIDENTIFIER NULL,
        applied_cohort NVARCHAR(10) NULL,
        min_total_credits INT NULL,
        min_gpa DECIMAL(3, 2) NULL,
        max_failed_credits INT NULL,
        english_requirement NVARCHAR(100) NULL,
        it_requirement NVARCHAR(100) NULL,
        conduct_required NVARCHAR(50) NULL,
        note NVARCHAR(MAX) NULL,
        created_at DATETIME2(7) NULL,
        updated_at DATETIME2(7) NULL,
        created_by UNIQUEIDENTIFIER NULL,
        updated_by UNIQUEIDENTIFIER NULL,
        deleted_at DATETIME2(7) NULL,
        deleted_by UNIQUEIDENTIFIER NULL,
        is_active BIT NULL
    );
END
ELSE
BEGIN
    IF COL_LENGTH('dbo.graduation_conditions', 'program_id') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD program_id UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'applied_cohort') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD applied_cohort NVARCHAR(10) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'min_total_credits') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD min_total_credits INT NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'min_gpa') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD min_gpa DECIMAL(3, 2) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'max_failed_credits') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD max_failed_credits INT NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'english_requirement') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD english_requirement NVARCHAR(100) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'it_requirement') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD it_requirement NVARCHAR(100) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'conduct_required') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD conduct_required NVARCHAR(50) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'note') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD note NVARCHAR(MAX) NULL;

    IF COL_LENGTH('dbo.graduation_conditions', 'created_at') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD created_at DATETIME2(7) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'updated_at') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD updated_at DATETIME2(7) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'created_by') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD created_by UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'updated_by') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD updated_by UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'deleted_at') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD deleted_at DATETIME2(7) NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'deleted_by') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD deleted_by UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_conditions', 'is_active') IS NULL
        ALTER TABLE dbo.graduation_conditions ADD is_active BIT NULL;

    IF COL_LENGTH('dbo.graduation_conditions', 'minimum_credits') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_conditions', 'min_total_credits') IS NOT NULL
        UPDATE dbo.graduation_conditions
        SET min_total_credits = minimum_credits
        WHERE min_total_credits IS NULL AND minimum_credits IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_conditions', 'minimum_gpa') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_conditions', 'min_gpa') IS NOT NULL
        UPDATE dbo.graduation_conditions
        SET min_gpa = TRY_CAST(minimum_gpa AS DECIMAL(3, 2))
        WHERE min_gpa IS NULL AND minimum_gpa IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_conditions', 'description') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_conditions', 'note') IS NOT NULL
        UPDATE dbo.graduation_conditions
        SET note = description
        WHERE note IS NULL AND description IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_conditions', 'code') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_conditions', 'applied_cohort') IS NOT NULL
        UPDATE dbo.graduation_conditions
        SET applied_cohort = LEFT(code, 10)
        WHERE applied_cohort IS NULL AND code IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_conditions', 'code') IS NOT NULL
        ALTER TABLE dbo.graduation_conditions DROP COLUMN code;
    IF COL_LENGTH('dbo.graduation_conditions', 'name') IS NOT NULL
        ALTER TABLE dbo.graduation_conditions DROP COLUMN name;
    IF COL_LENGTH('dbo.graduation_conditions', 'description') IS NOT NULL
        ALTER TABLE dbo.graduation_conditions DROP COLUMN description;
    IF COL_LENGTH('dbo.graduation_conditions', 'minimum_credits') IS NOT NULL
        ALTER TABLE dbo.graduation_conditions DROP COLUMN minimum_credits;
    IF COL_LENGTH('dbo.graduation_conditions', 'minimum_gpa') IS NOT NULL
        ALTER TABLE dbo.graduation_conditions DROP COLUMN minimum_gpa;
    IF COL_LENGTH('dbo.graduation_conditions', 'status') IS NOT NULL
        ALTER TABLE dbo.graduation_conditions DROP COLUMN status;
END;

/* ===================== graduation_results ===================== */
IF OBJECT_ID(N'dbo.graduation_results', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.graduation_results (
        id UNIQUEIDENTIFIER NOT NULL CONSTRAINT PK_graduation_results PRIMARY KEY,
        student_id UNIQUEIDENTIFIER NULL,
        condition_id UNIQUEIDENTIFIER NULL,
        gpa DECIMAL(3, 2) NULL,
        total_credits INT NULL,
        failed_credits INT NULL,
        [result] TINYINT NULL,
        classification TINYINT NULL,
        decision_date DATE NULL,
        reviewer UNIQUEIDENTIFIER NULL,
        note NVARCHAR(MAX) NULL,
        created_at DATETIME2(7) NULL,
        updated_at DATETIME2(7) NULL,
        created_by UNIQUEIDENTIFIER NULL,
        updated_by UNIQUEIDENTIFIER NULL,
        deleted_at DATETIME2(7) NULL,
        deleted_by UNIQUEIDENTIFIER NULL,
        is_active BIT NULL
    );
END
ELSE
BEGIN
    IF COL_LENGTH('dbo.graduation_results', 'student_id') IS NULL
        ALTER TABLE dbo.graduation_results ADD student_id UNIQUEIDENTIFIER NULL;

    IF COL_LENGTH('dbo.graduation_results', 'condition_id') IS NULL
        ALTER TABLE dbo.graduation_results ADD condition_id UNIQUEIDENTIFIER NULL;

    IF COL_LENGTH('dbo.graduation_results', 'total_credits') IS NULL
        ALTER TABLE dbo.graduation_results ADD total_credits INT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'created_at') IS NULL
        ALTER TABLE dbo.graduation_results ADD created_at DATETIME2(7) NULL;
    IF COL_LENGTH('dbo.graduation_results', 'updated_at') IS NULL
        ALTER TABLE dbo.graduation_results ADD updated_at DATETIME2(7) NULL;
    IF COL_LENGTH('dbo.graduation_results', 'created_by') IS NULL
        ALTER TABLE dbo.graduation_results ADD created_by UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_results', 'updated_by') IS NULL
        ALTER TABLE dbo.graduation_results ADD updated_by UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_results', 'deleted_at') IS NULL
        ALTER TABLE dbo.graduation_results ADD deleted_at DATETIME2(7) NULL;
    IF COL_LENGTH('dbo.graduation_results', 'deleted_by') IS NULL
        ALTER TABLE dbo.graduation_results ADD deleted_by UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_results', 'is_active') IS NULL
        ALTER TABLE dbo.graduation_results ADD is_active BIT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'graduation_condition_id') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'condition_id') IS NOT NULL
        UPDATE dbo.graduation_results
        SET condition_id = graduation_condition_id
        WHERE condition_id IS NULL AND graduation_condition_id IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'gpa') IS NULL
        ALTER TABLE dbo.graduation_results ADD gpa DECIMAL(3, 2) NULL;

    IF COL_LENGTH('dbo.graduation_results', 'cumulative_gpa') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'gpa') IS NOT NULL
        UPDATE dbo.graduation_results
        SET gpa = TRY_CAST(cumulative_gpa AS DECIMAL(3, 2))
        WHERE gpa IS NULL AND cumulative_gpa IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'failed_credits') IS NULL
        ALTER TABLE dbo.graduation_results ADD failed_credits INT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'result') IS NULL
        ALTER TABLE dbo.graduation_results ADD [result] TINYINT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'is_eligible') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
        UPDATE dbo.graduation_results
        SET [result] = CASE WHEN is_eligible = 1 THEN CAST(1 AS TINYINT) ELSE CAST(0 AS TINYINT) END
        WHERE [result] IS NULL;

    IF COL_LENGTH('dbo.graduation_results', 'classification') IS NULL
        ALTER TABLE dbo.graduation_results ADD classification TINYINT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'decision_date') IS NULL
        ALTER TABLE dbo.graduation_results ADD decision_date DATE NULL;

    IF COL_LENGTH('dbo.graduation_results', 'evaluated_at') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'decision_date') IS NOT NULL
        UPDATE dbo.graduation_results
        SET decision_date = CAST(evaluated_at AS DATE)
        WHERE decision_date IS NULL AND evaluated_at IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'reviewer') IS NULL
        ALTER TABLE dbo.graduation_results ADD reviewer UNIQUEIDENTIFIER NULL;

    IF COL_LENGTH('dbo.graduation_results', 'note') IS NULL
        ALTER TABLE dbo.graduation_results ADD note NVARCHAR(MAX) NULL;

    IF COL_LENGTH('dbo.graduation_results', 'evaluation_note') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'note') IS NOT NULL
        UPDATE dbo.graduation_results
        SET note = evaluation_note
        WHERE note IS NULL AND evaluation_note IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'result_status') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
        UPDATE dbo.graduation_results
        SET [result] = CASE
            WHEN LOWER(LTRIM(RTRIM(result_status))) LIKE N'%đạt%' OR LOWER(LTRIM(RTRIM(result_status))) LIKE N'%dat%' OR LOWER(LTRIM(RTRIM(result_status))) = N'pass' THEN CAST(1 AS TINYINT)
            WHEN LOWER(LTRIM(RTRIM(result_status))) LIKE N'%không%' OR LOWER(LTRIM(RTRIM(result_status))) = N'fail' THEN CAST(0 AS TINYINT)
            ELSE [result]
        END
        WHERE [result] IS NULL AND result_status IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'graduation_condition_id') IS NOT NULL
        ALTER TABLE dbo.graduation_results DROP COLUMN graduation_condition_id;
    IF COL_LENGTH('dbo.graduation_results', 'cumulative_gpa') IS NOT NULL
        ALTER TABLE dbo.graduation_results DROP COLUMN cumulative_gpa;
    IF COL_LENGTH('dbo.graduation_results', 'is_eligible') IS NOT NULL
        ALTER TABLE dbo.graduation_results DROP COLUMN is_eligible;
    IF COL_LENGTH('dbo.graduation_results', 'result_status') IS NOT NULL
        ALTER TABLE dbo.graduation_results DROP COLUMN result_status;
    IF COL_LENGTH('dbo.graduation_results', 'evaluation_note') IS NOT NULL
        ALTER TABLE dbo.graduation_results DROP COLUMN evaluation_note;
    IF COL_LENGTH('dbo.graduation_results', 'evaluated_at') IS NOT NULL
        ALTER TABLE dbo.graduation_results DROP COLUMN evaluated_at;
END;
