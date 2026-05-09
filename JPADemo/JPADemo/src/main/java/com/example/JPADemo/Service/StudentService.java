package com.example.JPADemo.Service;

import com.example.JPADemo.Model.Student;
import com.example.JPADemo.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public List<Student> getAllStudent() {
        return studentRepo.findAll();
    }

    public Student addStudent(Student student) {
        return studentRepo.save(student);

    }

    public Student getStdById(Integer rno) {
        return studentRepo.findById(rno).orElse(null);
    }

    public Student updateStudent(Student student) {
        return studentRepo.save(student);
    }
    public void deleteStudent(Integer rno) {
        studentRepo.deleteById(rno);
    }
    public void deleteAllStudent() {
        studentRepo.deleteAll();
    }

    public List<Student> getStdByTech(String tech) {
        return studentRepo.findByTechnology(tech);
    }



    public List<Student> getStudentByGenderAndTechnology(String gender, String technology) {
        return studentRepo.findByGenderAndTechnology(gender,technology);
    }


}
