package com.example.mapping;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MappingApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(MappingApplication.class, args);
		StudentRepository studentRepository = context.getBean(StudentRepository.class);
		MobileRepository mobileRepository = context.getBean(MobileRepository.class);

		Student student = new Student();
		student.setName("daniel");
		student.setAddress("mumbai");
		studentRepository.save(student);

		Mobile mobile = new Mobile();
		mobile.setModel("iPhone15");
		student.setMobile(mobile);

		mobile.setStudent(student);

		mobileRepository.save(mobile);
		
	}

}
