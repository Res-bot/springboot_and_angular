package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    //model class is a class which consists the properties along with the getter and setter method

    private int regdNo;
    private String nam;
    private String email;
    private int panno;

    @Override
    public String toString() {
        
        return "Student[regNo = " + regdNo + ", name = " + nam + " , email: " + email + ", panno = " + panno + "]";
    }


    
}
