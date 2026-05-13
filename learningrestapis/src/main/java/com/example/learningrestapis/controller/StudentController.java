package com.example.learningrestapis.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.learningrestapis.dto.AddStudentRequestDto;
import com.example.learningrestapis.dto.Studentdto;
import com.example.learningrestapis.service.StudentService;


@RestController
public class StudentController {
	
	private StudentService studentService;
	
	

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}

	@GetMapping("/students")
	public ResponseEntity<List<Studentdto>> getStudents()
	{
		return ResponseEntity.ok(studentService.getAllStudents());
	}
	
	@GetMapping("/students/{id}")
	public ResponseEntity<Studentdto> getStudentbyId(@PathVariable Long id)
	{
		return ResponseEntity.ok(studentService.getStudentbyId(id));
	}
	
	@PostMapping("/students")
	public ResponseEntity<Studentdto> createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto)
	{
		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
	}
	
	@DeleteMapping("/students/{id}")
	public ResponseEntity<Void> deleteStudentById(@PathVariable Long id)
	{
		studentService.deleteStudentById(id);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/students/{id}")
	public ResponseEntity<Studentdto> updateStudent(@PathVariable Long id,
												   @RequestBody AddStudentRequestDto addStudentRequestdto)
	{
		return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestdto));
	}
	
	@PatchMapping("/students/{id}")
	public ResponseEntity<Studentdto> updatePartialStudent(@PathVariable Long id,
														  @RequestBody Map<String,Object> updates)
	{
		return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
	}
}
