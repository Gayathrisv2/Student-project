package com.example.Student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student.Model.StudentIO;
import com.example.Student.Service.RegisterService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api")
public class RegisterController {

	@Autowired
	private RegisterService registerService;

	@PostMapping("/register")
	public ResponseEntity<StudentIO> register(@Valid @RequestBody StudentIO student) {
		StudentIO savedStudent = registerService.register(student);
		return ResponseEntity.ok(savedStudent);
	}
}
