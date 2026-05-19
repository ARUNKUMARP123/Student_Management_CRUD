package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")

public class StudentController {
	
@Autowired
private StudentService serv;


// CREATE
@PostMapping("/student")
public Student addStudent(@RequestBody Student data) {
	return serv.addStudent(data);
}
}
