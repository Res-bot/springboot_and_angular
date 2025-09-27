package com.example.practice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudController {

    @GetMapping
    public List<Stud> getSudents(){
        List<Stud> std = new ArrayList<>();
        std.add(new Stud(1, "Alice", "BCA"));
        std.add(new Stud(2, "Bonnie", "WitchCraft" ));
        return std;
    }

    @PostMapping
    public String addStudent(@RequestBody Stud stu){
        System.out.print("Received Student: " + stu);
        return "Student Received: " + stu.toString();
    }

    @GetMapping("/{id}")
    public String getStudentByIdAndCourse(@PathVariable int id, @RequestParam String course) {
        return "Student ID: " + id + ", Course: " + course;
    }
}
