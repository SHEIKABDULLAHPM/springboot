package com.example.GetPost.Service;

import com.example.GetPost.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    List<Student> students = new ArrayList<Student>(
            Arrays.asList(new Student(1, "sheik" , "AI"),
                    new  Student(2,"abdullah","Java"),
                    new  Student(3,"peer","ML"))
    );

    public List<Student> getAllStudent() {
        return students;
    }

    public Student addStudent(int rno, String name, String technology) {
        Student student = new Student(rno, name, technology);
        students.add(student);
        return student;
    }
}
