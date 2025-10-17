package com.example.student_app.controller;

import com.example.student_app.dao.StudentDAO;
import com.example.student_app.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    StudentDAO studentDAO;

    @Autowired
    public StudentController(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public void setStudent() {
        Student s1 = new Student( "Mayank", 22);
        studentDAO.save(s1);
        Student s2 = new Student( "Arjun", 21);
        studentDAO.save(s2);
        Student s3 = new Student( "Kartik", 23);
        studentDAO.save(s3);
        Student s4 = new Student( "Babu", 27);
        studentDAO.save(s4);
    }

    @GetMapping("/getstudents")
    public List<Student> getStudents(){
        //setStudent();
        return studentDAO.findAll();

    }
}
