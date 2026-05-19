package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;


@Service
public class StudentService {
	
@Autowired
private StudentRepo repo;

//CREATE
public Student addStudent(Student data)
{
	
	return repo.save(data);
}
	
// READ ALL
public List<Student> getAllStudents(){
	return repo.findAll();
}

public Student getStudentById(Long id) {
	return repo.findById(id).orElse(null);
}
}
