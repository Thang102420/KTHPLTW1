package com.example.demo.graduationconditions.controller;

import com.example.demo.graduationconditions.model.entity.GraduationCondition;
import com.example.demo.graduationconditions.service.GraduationConditionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/graduation-conditions")
@CrossOrigin
public class GraduationConditionApiController {
    private final GraduationConditionService service;

    public GraduationConditionApiController(GraduationConditionService service) {
        this.service = service;
    }

    @GetMapping
    public List<GraduationCondition> getAll() {
        return service.getAll();
    }

    @GetMapping("/page")
    public Page<GraduationCondition> getAllPaged(Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/search")
    public List<GraduationCondition> search(@RequestParam String appliedCohort) {
        return service.searchByCohort(appliedCohort);
    }

    @GetMapping("/by-program/{programId}")
    public List<GraduationCondition> byProgram(@PathVariable UUID programId) {
        return service.findByProgramId(programId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GraduationCondition> getById(@PathVariable UUID id) {
        GraduationCondition entity = service.getById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping
    public GraduationCondition create(@Valid @RequestBody GraduationCondition condition) {
        return service.create(condition);
    }

    @PutMapping("/{id}")
    public GraduationCondition update(@PathVariable UUID id, @Valid @RequestBody GraduationCondition condition) {
        return service.update(id, condition);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
