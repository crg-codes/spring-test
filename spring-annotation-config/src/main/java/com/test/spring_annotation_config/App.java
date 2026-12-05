package com.test.spring_annotation_config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        
        Student student=context.getBean(Student.class);
        Course course=context.getBean(Course.class);
        //Test test=context.getBean(Test.class);
        
        student.display();
        course.coutrseDetails();
        
        
        
        
    }
}
