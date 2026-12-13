package in.sp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.Entity.Student;
import in.sp.service.StudentService;

@RestController
public class StudentController {

	private StudentService studentService;

	public StudentController(StudentService service) {
		this.studentService = service;
	}

	@PostMapping("/student")
	public ResponseEntity<String> createStudent(@RequestBody Student student) {
		studentService.createStudent(student);

		return new ResponseEntity<>("Student Created Successfully", HttpStatus.OK);

	}

}
