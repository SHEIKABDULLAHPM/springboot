package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
        // automatically creation object


    ApplicationContext applicationContext = new ClassPathXmlApplicationContext("springconfig.xml");

    Student student = (Student) applicationContext.getBean("st1");
//    System.out.println(student.getAge() + " " + student.getName());
//    student.setAge(-24);
//    System.out.println(student.getAge());
      student.writeExam();


    }

}
