package com.example.firstspringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component
public class Student {
    @Autowired
    @Qualifier("sketch")
    private Writer writer;

    public static void show() {
        System.out.println("hello world");
    }

    public void writeExam() {
        writer.write();
    }

}
