package com.example.learningrestapis.service;

import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.learningrestapis.dto.AddStudentRequestDto;
import com.example.learningrestapis.dto.Studentdto;
import com.example.learningrestapis.entity.Student;
import com.example.learningrestapis.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
	
	private final StudentRepository studentRepository;
	private final ModelMapper modelMapper;

	public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper) {
		this.studentRepository = studentRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public List<Studentdto> getAllStudents() {
		List<Student> student = studentRepository.findAll();
		List<Studentdto> studentdto = student.stream()
				.map(s->modelMapper.map(student, Studentdto.class))
				.toList();
		return studentdto;
	}

	@Override
	public Studentdto getStudentbyId(Long id) {
		
		Student s = studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student Not Found"));
		return new Studentdto(
				s.getId(),
				s.getName(),
				s.getEmail());
				
	}

	@Override
	public Studentdto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
		Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
		Student student = studentRepository.save(newStudent);
		return modelMapper.map(student,Studentdto.class);
	}

	@Override
	public void deleteStudentById(Long id) {
		if(!studentRepository.existsById(id))
		{
			throw new IllegalArgumentException("Student Not found");
		}
		studentRepository.deleteById(id);
		
	}

	@Override
	public Studentdto updateStudent(Long id, AddStudentRequestDto addStudentRequestdto) {
		Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found "));
		modelMapper.map(addStudentRequestdto,student);
		student = studentRepository.save(student);
		return modelMapper.map(student, Studentdto.class);
	}

	@Override
	public Studentdto updatePartialStudent(Long id, Map<String, Object> updates) {
		Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found "));
		updates.forEach((field,value) -> {
			switch(field)
			{
			case "name" : student.setName((String)value);
						  break;
			case "email" : student.setEmail((String)value);
						   break;
			default : throw new IllegalArgumentException("Field Not Supoorted");
			}	
		});
		Student studentSaved = studentRepository.save(student);
		return modelMapper.map(studentSaved,Studentdto.class);
	}

}
