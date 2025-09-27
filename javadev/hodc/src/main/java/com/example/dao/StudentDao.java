package com.example.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.example.model.Student;

public class StudentDao {

    public Student getStudentById(int regdNo){
        Student stud = null;
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "reshma@2005";
        Connection conn = null;

        try {

            conn = DriverManager.getConnection(url, user, password);
            String sql = "SELECT * FROM Stu WHERE regdNo = " + regdNo;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if(rs.next()){
                stud = new Student();
                stud.setRegdNo(regdNo);
                stud.setNam(rs.getString("nam"));
                stud.setEmail(rs.getString("email")) ;
                stud.setPanno(rs.getInt("panno"));

            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }finally{
            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return stud;
    }
    
}
