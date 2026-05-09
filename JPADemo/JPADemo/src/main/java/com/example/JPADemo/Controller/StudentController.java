package com.example.JPADemo.Controller;

import com.example.JPADemo.Model.Student;
import com.example.JPADemo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.getAllStudent();
    }

    @GetMapping("/students/{rno}")
    public ResponseEntity<Student> getStudent(@PathVariable Integer rno) {
        Student student = studentService.getStdById(rno);
        if (student == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        Student student1 = studentService.addStudent(student);
        if (student1 == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(student1,HttpStatus.CREATED);
    }

    @PutMapping("/students")
    public Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/students/{rno}")
    public void deleteStudent(@PathVariable Integer rno) {
        studentService.deleteStudent(rno);
    }

    @DeleteMapping("/students/clear")
    public void deleteStudents() {
        studentService.deleteAllStudent();
    }

    @GetMapping("/students/technology/{tech}")
    public List<Student> getStudentsByTechnology(@PathVariable String tech) {
        return studentService.getStdByTech(tech);

    }

    @PostMapping("/students/filter")
    public List<Student> getStdByGenderAndTechnology(
            @RequestParam String gender,
            @RequestParam String technology) {

        return studentService.getStudentByGenderAndTechnology(gender, technology);
    }
}
