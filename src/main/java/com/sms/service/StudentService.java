package com.sms.service;

import com.sms.dto.Student;
import com.sms.model.StudentJdbcConnection;

import java.util.List;

public class StudentService {
    public void save(Student student) {
        // business logic
        student.setAddress(student.getAddress().trim().toLowerCase());
        StudentJdbcConnection studentJdbcConnection = new StudentJdbcConnection();
        studentJdbcConnection.save(student);
    }

    public List<Student> getAllStudents() {
        StudentJdbcConnection studentJdbcConnection = new StudentJdbcConnection();
        return studentJdbcConnection.select();
    }
}
