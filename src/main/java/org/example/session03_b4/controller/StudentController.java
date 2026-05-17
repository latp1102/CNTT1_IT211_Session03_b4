package org.example.session03_b4.controller;

import org.example.session03_b4.model.Student;
import org.example.session03_b4.model.StudentList;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @GetMapping(produces = {"application/xml", "application/json"})
    public StudentList getAllStudents() {
        List<Student> students = Arrays.asList(
                new Student("1", "Student 1", 8.5),
                new Student("2", "Student 2", 7.8),
                new Student("3", "Student 3", 9.2)
        );
        return new StudentList(students);
    }
}
