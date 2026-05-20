package com.example.demo.graduationresults.controller;

import com.example.demo.graduationresults.model.dto.GraduationResultView;
import com.example.demo.graduationresults.model.entity.GraduationResult;
import com.example.demo.graduationresults.service.GraduationExportService;
import com.example.demo.graduationresults.service.GraduationResultService;
import com.lowagie.text.DocumentException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/graduation-results")
@CrossOrigin
public class GraduationResultApiController {
    private final GraduationResultService service;
    private final GraduationExportService exportService;

    public GraduationResultApiController(GraduationResultService service,
                                         GraduationExportService exportService) {
        this.service = service;
        this.exportService = exportService;
    }

    @GetMapping
    public List<GraduationResultView> getAll() {
        return service.getAllViews();
    }

    @GetMapping("/page")
    public Page<GraduationResult> getAllPaged(Pageable pageable) {
        return service.getAll(pageable);
    }

    /**
     * Tim kiem: result (0/1), studentCode (VD: SV00011), hoac studentId (UUID).
     */
    @GetMapping("/search")
    public List<GraduationResultView> search(
            @RequestParam(required = false) Byte result,
            @RequestParam(required = false) String studentCode,
            @RequestParam(required = false) UUID studentId) {
        return service.searchViews(result, studentCode, studentId);
    }

    @GetMapping("/by-student/{studentId}")
    public List<GraduationResultView> byStudent(@PathVariable UUID studentId) {
        return service.findByStudentIdViews(studentId);
    }

    @GetMapping("/by-condition/{conditionId}")
    public List<GraduationResult> byCondition(@PathVariable UUID conditionId) {
        return service.findByConditionId(conditionId);
    }

    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportExcel() throws IOException {
        byte[] data = exportService.exportExcel(service.getAllViews());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=ket-qua-tot-nghiep.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }

    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportPdf() throws IOException, DocumentException {
        byte[] data = exportService.exportPdf(service.getAllViews());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=ket-qua-tot-nghiep.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(data);
    }

    @PostMapping("/run/{studentId}")
    public GraduationResult runGraduation(@PathVariable UUID studentId,
                                          @RequestParam UUID conditionId) {
        return service.runGraduation(studentId, conditionId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GraduationResult> getById(@PathVariable UUID id) {
        GraduationResult entity = service.getById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public GraduationResult create(@Valid @RequestBody GraduationResult result) {
        return service.create(result);
    }

    @PutMapping("/{id}")
    public GraduationResult update(@PathVariable UUID id, @Valid @RequestBody GraduationResult result) {
        return service.update(id, result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
