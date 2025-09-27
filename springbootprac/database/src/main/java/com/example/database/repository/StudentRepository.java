package com.example.database.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.database.entity.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {

    //custom method name
    Student findByName(String name );
    
}
