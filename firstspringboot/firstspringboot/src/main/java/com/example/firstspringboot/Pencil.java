package com.example.firstspringboot;

import jdk.jfr.Percentage;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Pencil implements Writer {
    public void write() {
        System.out.println("write with pencil");
    }
}
