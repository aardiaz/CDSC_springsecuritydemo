package com.cdsc.spirngmvcdemo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
	
	//add
	@GetMapping("/list")
	public String getTeacher() {

		return " teacher list";
	}
	
	
	@PostMapping("/add")
	public String addTeacher() {

		return "Add teacher";
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteTeacher() {

		return " delete teacher";
	}

}
