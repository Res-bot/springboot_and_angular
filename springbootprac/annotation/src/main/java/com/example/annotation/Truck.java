package com.example.annotation;

import org.springframework.stereotype.Component;

@Component
public class Truck implements Vehicle {
    @Override
    public String speed() {
        return "the speed of the truck is 100 kmph";
    }
}
