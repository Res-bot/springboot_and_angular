package com.example.byName;


import lombok.Getter;

import lombok.Setter;

@Getter
@Setter


public class Student {
    private Course course;

    @Override
    public String toString() {
        return "Student[ course = " + course + "]";
    }
}