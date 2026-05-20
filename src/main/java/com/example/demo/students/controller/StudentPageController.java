package com.example.demo.students.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentPageController {

    @GetMapping("/students")
    public String studentsPage() {
        return "forward:/students.html";
    }
}
