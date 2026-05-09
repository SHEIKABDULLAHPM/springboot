   package com.example.firstspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstspringbootApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(FirstspringbootApplication.class, args);
		Student student = applicationContext.getBean(Student.class);
		student.writeExam();

	}
}
