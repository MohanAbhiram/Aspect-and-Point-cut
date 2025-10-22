package com.example.Aspect.controller;

import com.example.Aspect.entity.Student;
import com.example.Aspect.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/Students")
public class StudentController {
    @Autowired
    private Service service;

    @GetMapping("/getStudentList")
    public ResponseEntity<List<Student>> getStudentList(){
        List<Student> studentList = service.getStudentList();
        return new ResponseEntity<>(studentList, HttpStatus.OK);
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student s = service.addStudent(student);
        return new ResponseEntity<>(s, HttpStatus.OK);
    }
}
