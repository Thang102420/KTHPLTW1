/*
 * DB tu testtq.sql co the co ca cot outcome (TINYINT) va result (BIT).
 * Dong bo outcome tu result cu, sau do xoa cot result legacy.
 */
IF OBJECT_ID(N'dbo.graduation_results', N'U') IS NOT NULL
BEGIN
    IF COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
       AND COL_LENGTH('dbo.graduation_results', 'outcome') IS NOT NULL
    BEGIN
        UPDATE dbo.graduation_results
        SET outcome = CASE WHEN result = 1 THEN 1 ELSE 0 END
        WHERE outcome IS NULL AND result IS NOT NULL;
    END

    IF COL_LENGTH('dbo.graduation_results', 'result') IS NOT NULL
    BEGIN
        ALTER TABLE dbo.graduation_results DROP COLUMN result;
    END
END;
