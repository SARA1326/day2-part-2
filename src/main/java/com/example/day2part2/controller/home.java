package com.example.day2part2.controller;

import com.example.day2part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class home {
    @GetMapping("/")
    public ArrayList<StudentModel> getStudent() {
        ArrayList<StudentModel> students = new ArrayList<>();
        StudentModel student1 = new StudentModel(1,"rahul","rahul@123");
        StudentModel student2 = new StudentModel(2,"kumar","kumar@123");
        StudentModel student3 = new StudentModel(3,"SHYAM","kumarshyam@12S3");
        StudentModel student4 = new StudentModel(4,"saransh","saransh@123");
        StudentModel student5 = new StudentModel(5,"rudraksh","rudraksh@123");
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);
        students.add(student5);
        return students;
    }

}