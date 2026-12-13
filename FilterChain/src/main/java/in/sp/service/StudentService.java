package in.sp.service;

import org.springframework.stereotype.Service;

import in.sp.Entity.Student;

@Service
public class StudentService {

	public void createStudent(Student std) {

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Student Created Successfully");

		System.out.println("Student Details " + std.toString());

	}

}
