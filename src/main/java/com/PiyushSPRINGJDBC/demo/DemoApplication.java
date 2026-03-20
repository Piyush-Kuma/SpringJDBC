package com.PiyushSPRINGJDBC.demo;

import com.PiyushSPRINGJDBC.demo.model.Student;
import com.PiyushSPRINGJDBC.demo.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(DemoApplication.class,args);
		Student s = context.getBean(Student.class);


		s.setRollNo(101);
		s.setName("piyush");
		s.setMarks(97);
		StudentService service = context.getBean(StudentService.class);
		service.addStudent(s);

		List<Student> student = service.getStudents();
		System.out.println(student);
	}

}
