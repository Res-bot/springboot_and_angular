package com.example.constinj2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test2 {
    public static void main(String[] args) {
        ApplicationContext con2 = new ClassPathXmlApplicationContext("applicationCo.xml");
        Employee em = (Employee) con2.getBean("emp");
        System.out.println(em);

    }
    
}
