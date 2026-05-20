package com.example.demo.graduationconditions.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GraduationPageController {

    @GetMapping("/graduation-conditions")
    public String graduationConditionsPage() {
        return "forward:/graduation-conditions.html";
    }

    @GetMapping("/graduation-results")
    public String graduationResultsPage() {
        return "forward:/graduation-results.html";
    }
}
