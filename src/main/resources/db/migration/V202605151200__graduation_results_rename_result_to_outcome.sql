/*
 * Cot "result" la tu khoa SQL Server -> Hibernate co the sinh SQL loi.
 * Doi ten cot thanh "outcome" (giu nguyen y nghia TINYINT).
 */
IF OBJECT_ID(N'dbo.graduation_results', N'U') IS NOT NULL
BEGIN
    IF COL_LENGTH('dbo.graduation_results', 'outcome') IS NULL
    BEGIN
        IF COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
            EXEC sp_rename N'dbo.graduation_results.result', N'outcome', N'COLUMN';
        ELSE
            ALTER TABLE dbo.graduation_results ADD outcome TINYINT NULL;
    END
END;
