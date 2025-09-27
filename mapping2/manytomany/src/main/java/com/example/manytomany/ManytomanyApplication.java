package com.example.manytomany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ManytomanyApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(ManytomanyApplication.class, args);
		StudentRepository studentRepository = context.getBean(StudentRepository.class);
		SubjectRepository subjectRepository = context.getBean(SubjectRepository.class);

		//create the object of subject

		Subject express = new Subject();
		express.setName("express");

		subjectRepository.save(express);

		Subject react = new Subject();
		react.setName("react");

		subjectRepository.save(react);

		//create the object of student
		Student reshma = new Student();

		reshma.setName("RESHMA");
		reshma.setAddress("kharagpur");

		studentRepository.save(reshma);

		



		express.getStudents().add(reshma);

		reshma.getSubjects().add(react);

		studentRepository.save(reshma);
		subjectRepository.save(express);
	}

}
