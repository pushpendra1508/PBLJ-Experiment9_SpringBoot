package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Main application class
 */
public class App {
    public static void main(String[] args) {
        
        System.out.println("Initializing Spring Context...");

        // 1. Initialize the Spring Context using our Java config class
        ApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Context initialized.");

        // 2. Ask the Spring Context for the "Student" bean
        // We are NOT doing: Student s = new Student(new Course());
        // Spring does all the work for us.
        Student student = context.getBean(Student.class);

        System.out.println("Got Student bean. Calling method...");
        
        // 3. Call the method to prove it works
        student.displayStudentInfo();

        // 4. Close the context (good practice)
        ((AnnotationConfigApplicationContext) context).close();
    }
}
