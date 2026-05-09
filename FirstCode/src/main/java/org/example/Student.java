package org.example;

import lombok.Data;

@Data

public class Student {

    public Student() {
        System.out.println("Student constructor");
    }
    public void show()
    {

        System.out.println("In show method");

    }

}
