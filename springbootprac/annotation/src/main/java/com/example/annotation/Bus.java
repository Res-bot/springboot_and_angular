package com.example.annotation;

import org.springframework.stereotype.Component;

@Component
public class Bus implements Vehicle {
    @Override
    public String speed() {
        return "The speed of Bus is 100 kmph";
    }
}
