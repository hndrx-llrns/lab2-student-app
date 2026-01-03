package com.h2.database.group4.lab3.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/students")

public class StudentController{
	private List<Student> students = new ArrayList<>();
	
	@PostMapping
	public String addStudent(@RequestBody Student student) {
		students.add(student);
		return "Student has been added in the database";
	}
	@GetMapping
	public List<Student> getStudents(){
		return students;
	}
	@DeleteMapping("/{lastName}")
	public String deleteStudent(@PathVariable String lastName) {
		boolean removed = students.removeIf(s -> s.getLastName().equalsIgnoreCase(lastName));
		if (removed) {
			return "The student has been removed";
			}
		return "Student not in database";
	}
} 

