package com.sms.model;

import com.sms.dto.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentJdbcConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/swsc_app_sd18";
    private static final String USER = "postgres";
    private static final String PASSWORD = "root";

    public void save(Student s) {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully.");
            String insertSQL = "INSERT INTO student (name,phone,gender, address) VALUES (?, ?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(insertSQL);
            pstmt.setString(1, s.getName());
            pstmt.setString(2, s.getAddress());
            pstmt.setString(3, s.getGender());
            pstmt.setString(4, s.getAddress());
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows inserted: " + rowsAffected);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Student> select() {
        List<Student> students = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully.");
            String selectSql = "select * from student";
//            Statement pstmt = conn.createStatement();
//            ResultSet rs = pstmt.executeQuery(selectSql);
            PreparedStatement pstmt = conn.prepareStatement(selectSql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getLong(1));
                student.setName(rs.getString(2));
                student.setPhone(rs.getString(3));
                student.setGender(rs.getString(4));
                student.setAddress(rs.getString(5));
                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }
}
