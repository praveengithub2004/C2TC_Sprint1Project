package com.placement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.placement.entity.College;
import com.placement.service.CollegeService;
import org.springframework.web.bind.annotation.CrossOrigin;


@RestController
@CrossOrigin( origins = "http://localhost:4200/")
@RequestMapping("/api/colleges")
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }

    // Create College
    @PostMapping
    public College addCollege(@RequestBody College college) {
        return collegeService.saveCollege(college);
    }

    // Get All Colleges
    @GetMapping
    public List<College> getColleges() {
        return collegeService.getAllColleges();
    }

    // Get College by ID
    @GetMapping("/{id}")
    public College getCollege(@PathVariable Long id) {
        return collegeService.getCollegeById(id);
    }

    // Delete College
    @DeleteMapping("/{id}")
    public String deleteCollege(@PathVariable Long id) {
        collegeService.deleteCollege(id);
        return "College deleted successfully";
    }
}
