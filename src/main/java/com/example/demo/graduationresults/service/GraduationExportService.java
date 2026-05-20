package com.example.demo.graduationresults.service;

import com.example.demo.graduationresults.model.dto.GraduationResultView;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class GraduationExportService {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public byte[] exportExcel(List<GraduationResultView> rows) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Ket qua tot nghiep");
            String[] headers = {
                    "Mã SV", "Họ tên", "Khoa xét", "Khóa", "GPA", "Tín chỉ", "Tín chỉ nợ",
                    "Kết quả", "Xếp loại", "Ngày quyết định", "Ghi chú", "Trạng thái"
            };
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                headerRow.createCell(i).setCellValue(headers[i]);
            }

            int rowIdx = 1;
            for (GraduationResultView v : rows) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(nullSafe(v.getStudentCode()));
                row.createCell(1).setCellValue(nullSafe(v.getStudentName()));
                row.createCell(2).setCellValue(nullSafe(v.getKhoa()));
                row.createCell(3).setCellValue(nullSafe(v.getAppliedCohort()));
                row.createCell(4).setCellValue(v.getGpa() != null ? v.getGpa().doubleValue() : 0);
                row.createCell(5).setCellValue(v.getTotalCredits() != null ? v.getTotalCredits() : 0);
                row.createCell(6).setCellValue(v.getFailedCredits() != null ? v.getFailedCredits() : 0);
                row.createCell(7).setCellValue(outcomeLabelVi(v.getResult()));
                row.createCell(8).setCellValue(classificationLabelVi(v.getClassification()));
                row.createCell(9).setCellValue(v.getDecisionDate() != null ? v.getDecisionDate().format(DATE_FMT) : "");
                row.createCell(10).setCellValue(nullSafe(v.getNote()));
                row.createCell(11).setCellValue(Boolean.TRUE.equals(v.getIsActive()) ? "Kích hoạt" : "Vô hiệu");
            }

            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public byte[] exportPdf(List<GraduationResultView> rows) throws DocumentException, IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4.rotate(), 36, 36, 36, 36);
        PdfWriter.getInstance(document, out);
        document.open();

        Font titleFont = unicodeFont(14, Font.BOLD);
        document.add(new Phrase("Danh sách kết quả xét tốt nghiệp", titleFont));
        document.add(new Phrase(" "));

        PdfPTable table = new PdfPTable(12);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{7f, 12f, 12f, 5f, 5f, 6f, 6f, 7f, 8f, 8f, 14f, 6f});

        Font headerFont = unicodeFont(8, Font.BOLD);
        addHeader(table, "Mã SV", headerFont);
        addHeader(table, "Họ tên", headerFont);
        addHeader(table, "Khoa xét", headerFont);
        addHeader(table, "Khóa", headerFont);
        addHeader(table, "GPA", headerFont);
        addHeader(table, "Tín chỉ", headerFont);
        addHeader(table, "TC nợ", headerFont);
        addHeader(table, "Kết quả", headerFont);
        addHeader(table, "Xếp loại", headerFont);
        addHeader(table, "Ngày QĐ", headerFont);
        addHeader(table, "Ghi chú", headerFont);
        addHeader(table, "TT", headerFont);

        Font cellFont = unicodeFont(8, Font.NORMAL);
        for (GraduationResultView v : rows) {
            addCell(table, nullSafe(v.getStudentCode()), cellFont);
            addCell(table, nullSafe(v.getStudentName()), cellFont);
            addCell(table, nullSafe(v.getKhoa()), cellFont);
            addCell(table, nullSafe(v.getAppliedCohort()), cellFont);
            addCell(table, v.getGpa() != null ? v.getGpa().toPlainString() : "-", cellFont);
            addCell(table, str(v.getTotalCredits()), cellFont);
            addCell(table, str(v.getFailedCredits()), cellFont);
            addCell(table, outcomeLabelVi(v.getResult()), cellFont);
            addCell(table, classificationLabelVi(v.getClassification()), cellFont);
            addCell(table, v.getDecisionDate() != null ? v.getDecisionDate().format(DATE_FMT) : "-", cellFont);
            addCell(table, nullSafe(v.getNote()), cellFont);
            addCell(table, Boolean.TRUE.equals(v.getIsActive()) ? "Kích hoạt" : "Vô hiệu", cellFont);
        }

        document.add(table);
        document.close();
        return out.toByteArray();
    }

    private static void addHeader(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }

    private static void addCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text != null ? text : "", font));
        table.addCell(cell);
    }

    private static Font unicodeFont(float size, int style) {
        try {
            String winDir = System.getenv("WINDIR");
            if (winDir != null) {
                String arial = winDir + "\\Fonts\\arial.ttf";
                BaseFont bf = BaseFont.createFont(arial, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                return new Font(bf, size, style);
            }
        } catch (Exception ignored) {
            // fallback below
        }
        return FontFactory.getFont(FontFactory.HELVETICA, size, style);
    }

    static String outcomeLabel(Byte result) {
        return outcomeLabelVi(result);
    }

    static String outcomeLabelVi(Byte result) {
        if (result == null) {
            return "-";
        }
        return result == 1 ? "Đạt" : "Không đạt";
    }

    static String classificationLabel(Byte classification) {
        return classificationLabelVi(classification);
    }

    static String classificationLabelVi(Byte classification) {
        if (classification == null) {
            return "-";
        }
        return switch (classification) {
            case 1 -> "Xuất sắc";
            case 2 -> "Giỏi";
            case 3 -> "Khá";
            case 4 -> "Trung bình";
            default -> String.valueOf(classification);
        };
    }

    private static String nullSafe(String s) {
        return s != null ? s : "";
    }

    private static String str(Integer n) {
        return n != null ? String.valueOf(n) : "-";
    }
}
