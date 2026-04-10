package com.cdsc.spirngmvcdemo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

	@GetMapping("/list")
	public String getStudents() {

		return "List of students";
	}
	
	//add student 
	@PostMapping("/add")
	public String addStudent() {

		return "Add student";
	}
	
	//delete 
	@DeleteMapping("/delete")
	public String deleteStudent() {

		return "Delete student";
	}
	
}
