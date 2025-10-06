package org.example.controller;

import org.example.factory.ContentFactory;
import org.example.factory.FactoryProducer;
import org.example.model.Course;

public class CourseController {
    public void createCourseForUser(String userType) {
        ContentFactory factory = FactoryProducer.getFactory("course");
        Course course = (Course) factory.createContent(userType);
        System.out.println("Tạo khóa học thành công: " + course);
    }
}
