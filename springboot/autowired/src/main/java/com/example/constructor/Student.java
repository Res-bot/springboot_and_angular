package com.example.constructor;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Student {
    private Course course;

    @Override
    public String toString() {
        return "Student[ course = " + course + "]";
    }
}