package com.example.firstspringboot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Sketch implements Writer{

    public void write() {
        System.out.println("Write with sketch");
    }
}
