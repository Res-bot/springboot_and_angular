package com.example.constructor;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class Course {
    private int id;
    private String name;
    public int duration;


    @Override
    public String toString() {
        return "Course[id: " + id + " name: "+ name + " duration: " + duration+ "]";
    }
}