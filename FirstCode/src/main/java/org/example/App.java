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
        Student student = (Student) applicationContext.getBean("st2");
        student.show();
//        System.out.println( "Hello World!" );

        // --  own object creation
//         Student student = new Student();
//        student.show();


    }

}
