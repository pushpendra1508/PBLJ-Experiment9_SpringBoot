package com.example;

public class Student {

    // 1. The Student class has a dependency on Course
    private Course course;

    // 2. The dependency is injected via the constructor.
    // Spring will automatically find a "Course" bean and pass it in here.
    // This is called "Constructor Injection".
    public Student(Course course) {
        this.course = course;
    }

    public void displayStudentInfo() {
        System.out.println("Student is enrolled in:");
        // Call the method on the injected dependency
        course.displayCourseName();
    }
}
