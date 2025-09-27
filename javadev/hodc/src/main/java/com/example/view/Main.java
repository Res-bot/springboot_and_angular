package com.example.view;

import com.example.dao.StudentDao;

public class Main {
    public static void main(String[] args) {
        System.out.println(new StudentDao().getStudentById(40));
    }
}