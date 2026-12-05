package com.test.spring_java_config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        
        Student student1=(Student) context.getBean("student1");
        Student student2=(Student) context.getBean("student2");
        
        student1.displayStudent();
        student2.displayStudent();
        

    }
}
