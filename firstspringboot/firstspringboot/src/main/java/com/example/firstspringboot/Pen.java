package com.example.firstspringboot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Pen implements Writer {

    public void pen() {
        System.out.println("Pen is created");
    }

    public void write() {
        System.out.println("writing using my pen");
    }
}
