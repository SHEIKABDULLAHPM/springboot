package com.example.StudentCrud.Controller;

import com.example.StudentCrud.Model.Student;
import com.example.StudentCrud.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public List<Student> studentsList() {
        return studentService.getStudents();
    }

    @GetMapping("/students/{rno}")
    public Student getStudent(@PathVariable int rno) {
        return studentService.getStdByRno(rno);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);

    }

    @PutMapping("/students")
    public Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/students/{rno}")
    public String deleteStudent(@PathVariable int rno) {
        return studentService.deleteStudent(rno);
    }
}
