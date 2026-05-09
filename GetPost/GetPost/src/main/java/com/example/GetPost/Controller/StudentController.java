package com.example.GetPost.Controller;

import com.example.GetPost.Model.Student;
import com.example.GetPost.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class StudentController {
    @Autowired
    StudentService studentService;


    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudent();
    }

    @PostMapping("/students/register")
    public Student registerStudent(
            @RequestParam("rno") int rno,
            @RequestParam("name") String name,
            @RequestParam("tech") String technology
    ) {
        return studentService.addStudent(rno, name, technology);

    }
}
