package com.example.learningrestapis.service;

import java.util.List;
import java.util.Map;


import com.example.learningrestapis.dto.AddStudentRequestDto;
import com.example.learningrestapis.dto.Studentdto;

public interface StudentService {
	

	List<Studentdto> getAllStudents();

	Studentdto getStudentbyId(Long id);

	Studentdto createNewStudent(AddStudentRequestDto addStudentRequestDto);

	void deleteStudentById(Long id);

	Studentdto updateStudent(Long id, AddStudentRequestDto addStudentRequestdto);

	Studentdto updatePartialStudent(Long id, Map<String, Object> updates);
	
}
