-- Add new fields to graduation_conditions table
-- khoa, yeuCauTiengAnh, yeuCauTinHoc, daoDucTot

IF NOT EXISTS (
    SELECT * FROM sys.columns 
    WHERE object_id = OBJECT_ID('graduation_conditions') 
    AND name = 'khoa'
)
BEGIN
    ALTER TABLE graduation_conditions
    ADD khoa NVARCHAR(100) NULL;
END

IF NOT EXISTS (
    SELECT * FROM sys.columns 
    WHERE object_id = OBJECT_ID('graduation_conditions') 
    AND name = 'yeu_cau_tieng_anh'
)
BEGIN
    ALTER TABLE graduation_conditions
    ADD yeu_cau_tieng_anh BIT NULL;
END

IF NOT EXISTS (
    SELECT * FROM sys.columns 
    WHERE object_id = OBJECT_ID('graduation_conditions') 
    AND name = 'yeu_cau_tin_hoc'
)
BEGIN
    ALTER TABLE graduation_conditions
    ADD yeu_cau_tin_hoc BIT NULL;
END

IF NOT EXISTS (
    SELECT * FROM sys.columns 
    WHERE object_id = OBJECT_ID('graduation_conditions') 
    AND name = 'dao_duc_tot'
)
BEGIN
    ALTER TABLE graduation_conditions
    ADD dao_duc_tot BIT NULL;
END

-- Update existing records to set default values for new boolean fields
UPDATE graduation_conditions
SET yeu_cau_tieng_anh = 0,
    yeu_cau_tin_hoc = 0,
    dao_duc_tot = 0
WHERE yeu_cau_tieng_anh IS NULL
   OR yeu_cau_tin_hoc IS NULL
   OR dao_duc_tot IS NULL;
