/*
 * Bo sung an toan cho graduation_results: them cot thieu + copy du lieu tu cot cu.
 * Khong DROP cot cu (tranh loi FK/constraint); Hibernate chi doc cot map trong entity.
 */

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
    IF COL_LENGTH('dbo.graduation_results', 'gpa') IS NULL
        ALTER TABLE dbo.graduation_results ADD gpa DECIMAL(3, 2) NULL;
    IF COL_LENGTH('dbo.graduation_results', 'total_credits') IS NULL
        ALTER TABLE dbo.graduation_results ADD total_credits INT NULL;
    IF COL_LENGTH('dbo.graduation_results', 'failed_credits') IS NULL
        ALTER TABLE dbo.graduation_results ADD failed_credits INT NULL;
    IF COL_LENGTH('dbo.graduation_results', 'result') IS NULL
        ALTER TABLE dbo.graduation_results ADD [result] TINYINT NULL;
    IF COL_LENGTH('dbo.graduation_results', 'classification') IS NULL
        ALTER TABLE dbo.graduation_results ADD classification TINYINT NULL;
    IF COL_LENGTH('dbo.graduation_results', 'decision_date') IS NULL
        ALTER TABLE dbo.graduation_results ADD decision_date DATE NULL;
    IF COL_LENGTH('dbo.graduation_results', 'reviewer') IS NULL
        ALTER TABLE dbo.graduation_results ADD reviewer UNIQUEIDENTIFIER NULL;
    IF COL_LENGTH('dbo.graduation_results', 'note') IS NULL
        ALTER TABLE dbo.graduation_results ADD note NVARCHAR(MAX) NULL;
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

    IF COL_LENGTH('dbo.graduation_results', 'cumulative_gpa') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'gpa') IS NOT NULL
        UPDATE dbo.graduation_results
        SET gpa = TRY_CAST(cumulative_gpa AS DECIMAL(3, 2))
        WHERE gpa IS NULL AND cumulative_gpa IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'is_eligible') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
        UPDATE dbo.graduation_results
        SET [result] = CASE WHEN is_eligible = 1 THEN CAST(1 AS TINYINT) ELSE CAST(0 AS TINYINT) END
        WHERE [result] IS NULL;

    IF COL_LENGTH('dbo.graduation_results', 'evaluated_at') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'decision_date') IS NOT NULL
        UPDATE dbo.graduation_results
        SET decision_date = CAST(evaluated_at AS DATE)
        WHERE decision_date IS NULL AND evaluated_at IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'evaluation_note') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'note') IS NOT NULL
        UPDATE dbo.graduation_results
        SET note = evaluation_note
        WHERE note IS NULL AND evaluation_note IS NOT NULL;

    IF COL_LENGTH('dbo.graduation_results', 'result_status') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
        UPDATE dbo.graduation_results
        SET [result] = CASE
            WHEN LOWER(LTRIM(RTRIM(result_status))) IN (N'pass', N'dat', N'đạt', N'dạt') THEN CAST(1 AS TINYINT)
            WHEN LOWER(LTRIM(RTRIM(result_status))) IN (N'fail', N'khong dat', N'không đạt') THEN CAST(0 AS TINYINT)
            ELSE [result]
        END
        WHERE [result] IS NULL AND result_status IS NOT NULL;
END;
