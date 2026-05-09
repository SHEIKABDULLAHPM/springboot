package org.example;

public class Student {
    private int age;
    private String name;
//    Pen pen = new Pen();    --- manual object creation

    private Pen pen;
    public Student() {
    }

    public Pen getPen() {
        return pen;
    }

    public void setPen(Pen pen) {
        this.pen = pen;
    }

    public void show()
    {

        System.out.println("In show method");

    }

    public int getAge() {
        System.out.println("Student age is changing");
        if (age < 0) { return 0;
        } else {
            return age;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {

        this.age = age;
    }
    public void writeExam() {
        System.out.println("In writeExam method");
       pen.write();
    }
}
