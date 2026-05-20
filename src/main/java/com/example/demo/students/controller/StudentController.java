package com.example.demo.students.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.students.model.entity.Student;
import com.example.demo.students.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Students", description = "API quan ly thong tin sinh vien")
@RestController
@RequestMapping("/api/students")
@CrossOrigin // cho phép frontend gọi
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    @Operation(summary = "Lay tat ca sinh vien")
    public List<Student> getAll() {
        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    @Operation(summary = "Lay sinh vien theo ID")
    public Student getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    // CREATE
    @PostMapping
    @Operation(summary = "Them sinh vien moi")
    public Student create(@RequestBody Student student) {
        return service.create(student);
    }

    // UPDATE
    @PutMapping("/{id}")
    @Operation(summary = "Cap nhat thong tin sinh vien")
    public Student update(@PathVariable UUID id,
                          @RequestBody Student student) {
        return service.update(id, student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @Operation(summary = "Xoa sinh vien theo ID")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }

    // SEARCH BY NAME
    @GetMapping("/search")
    @Operation(summary = "Tim sinh vien theo ten")
    public List<Student> search(@RequestParam String full_name) {
        return service.search(full_name);
    }

}