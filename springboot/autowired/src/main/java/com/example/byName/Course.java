package com.example.byName;

import lombok.Getter;

import lombok.Setter;

@Getter
@Setter


public class Course {
    private int id;
    private String name;
    public int duration;

    @Override
    public String toString() {
        return "Course[id: " + id + " name: "+ name + " duration: " + duration+ "]";
    }
}