package com.example.database;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.database.entity.Student;
import com.example.database.repository.StudentRepository;

// import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class DatabaseApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DatabaseApplication.class, args);
		StudentRepository studentRepository = context.getBean(StudentRepository.class);
		// Student st = new Student();
		// st.setName("Reshma");
		// st.setAddress("kharagpur");
		// st.setCourse("springboot");

		// Student student = studentRepository.save(st);
		// System.out.print(student);

            // List<Student> students = new ArrayList<>();
            // students.add(new Student(0, "Alice", "Bhubaneswar", "BCA"));
            // students.add(new Student(0, "Bob", "Cuttack", "MCA"));
            // students.add(new Student(0, "Charlie", "Puri", "MBA"));
            // students.add(new Student(0, "David", "Rourkela", "B.Tech"));

            // // Save all students into database
            // studentRepository.saveAll(students);

            // Iterable<Student> it = studentRepository.saveAll(students);

			// for(Student s : it){
			// 	System.out.println(s);
			// }


			// Student st1 = studentRepository.findById(2).get();
			// st1.setName("Annabelle");
			// st1.setAddress("Mystic Falls");
			// st1.setCourse("MERN");
			// studentRepository.save(st1);
			// System.out.print(st1);

			// studentRepository.deleteById(54);
			// studentRepository.deleteById(55);
			// studentRepository.deleteById(56);
			// studentRepository.deleteById(102);

			// List<Integer> deleteall = List.of(103,104,105,106,152,153,154,155,156,202,203,204,205,206);
			// studentRepository.deleteAllById(deleteall);

			Student byName = studentRepository.findByName("Annabelle");
			System.out.println(byName);



        };
	}

