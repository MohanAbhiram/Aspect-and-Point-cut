package com.example.Aspect.service;

import com.example.Aspect.entity.Student;
import com.example.Aspect.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getStudentList(){
        System.out.println("Fetching List of Students");
        return studentRepository.findAll();
    }

    public Student addStudent(Student student){
        System.out.println("Adding student to table");
        return studentRepository.save(student);
    }
}
