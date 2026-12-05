package com.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("config.xml");
        
        Student student=(Student) applicationContext.getBean("studentbean"); 
        Student student1=(Student) applicationContext.getBean("studentbean1"); 
        
        
        System.out.println(student.getName());
        student1.display();
    }
}
