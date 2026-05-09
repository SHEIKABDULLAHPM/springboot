package com.example.JPADemo.Repository;

import com.example.JPADemo.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

    List<Student> findByTechnology(String tech); // user defined decalring method


    // native query
    @Query(
            value = "SELECT * FROM student WHERE gender = :gender AND technology = :technology",
            nativeQuery = true
    )
    List<Student> findByGenderAndTechnology(
            @Param("gender") String gender,
            @Param("technology") String technology
    );
}
