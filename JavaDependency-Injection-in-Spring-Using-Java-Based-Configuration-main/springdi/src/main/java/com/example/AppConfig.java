package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 1. Mark this class as a Spring Configuration
@Configuration
public class AppConfig {

    // 2. Define a "Bean" for Course
    // This tells Spring: "If anyone needs a Course, run this method"
    @Bean
    public Course course() {
        // We create the object here
        return new Course();
    }

    // 3. Define a "Bean" for Student
    // This tells Spring: "If anyone needs a Student, run this method"
    @Bean
    public Student student() {
        // 4. We manually call course() to get the Course bean
        // Spring is smart and will inject the *same* Course bean created above.
        // This is how the dependency is wired.
        return new Student(course());
    }
}
