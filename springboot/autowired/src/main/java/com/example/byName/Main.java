package com.example.byName;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext con = new ClassPathXmlApplicationContext("config1.xml");
		Student s = con.getBean("s1", Student.class);
		System.out.println(s);
	}
}