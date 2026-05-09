package com.example.StudentCrud.Service;

import com.example.StudentCrud.Model.Student;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Service
public class StudentService {

    List<Student> students =  new ArrayList<>(
            Arrays.asList(
                        new Student(1,"sheik","AI"),
                        new Student(2,"abdullah","data analysis")
            )
    );

    public Student getStdByRno(int rno) {
        for (Student student : students) {
            if (student.getRno() == rno) {
                return student;
            }
        }
        return null;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;

    }

    public Student updateStudent(Student student) {
        for (Student stud : students) {
            if (stud.getRno() == student.getRno()) {
                students.set(stud.getRno(), student);
            }
        }
        return student;
    }

    public String deleteStudent(int rno) {

        for (Student student : students) {
            if(student.getRno() == rno) {
                students.remove(student);
                return student.toString() + "removed successfully";
            }
        }
        return "not found";
      }
}