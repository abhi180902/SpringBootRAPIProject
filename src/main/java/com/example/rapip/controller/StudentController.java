package com.example.rapip.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.rapip.entity.Student;
import com.example.rapip.exception.StudentNotFoundException;
import com.example.rapip.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	StudentRepository repo;

	// ✅ Get all students
	// GET: localhost:1234/student
	@GetMapping
	public List<Student> getAllStudents() {
		List<Student> student =  repo.findAll();
		return student;
	}

	// ✅ Get student by ID
	// GET: localhost:1234/student/1
	@GetMapping("/{id}")
	public Student getStudent(@PathVariable int id) {
		Student student = repo.findById(id)
				.orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
		return student;
	}

	// ✅ Add new student
	// POST: localhost:1234/student/add
	@PostMapping("/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public Student createStudent(@RequestBody Student student) {
		return repo.save(student);
	}

	// ✅ Update existing student (full update)
	// PUT: localhost:1234/student/update/1
	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student newStudentData) {
		Student student = repo.findById(id)
				.orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

		student.setName(newStudentData.getName());
		student.setPercentage(newStudentData.getPercentage());
		student.setBranch(newStudentData.getBranch());

		return repo.save(student);
	}
	
	@DeleteMapping("/delete/{id}")
	@ResponseStatus(code=HttpStatus.NO_CONTENT)
	public void deleteStudent(@PathVariable int id) {
		Student student =  repo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with id: " + id));
		repo.delete(student);
	}
}
