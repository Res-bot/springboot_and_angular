package com.example.annotation;

import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle {
    @Override
    public String speed() {

        return "the speed of Car is 50 kmph";
    }   
}
