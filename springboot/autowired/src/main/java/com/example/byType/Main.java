package com.example.byType;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext con = new ClassPathXmlApplicationContext("config2.xml");
		Student s = con.getBean("s2", Student.class);
		System.out.println(s);
	}
}