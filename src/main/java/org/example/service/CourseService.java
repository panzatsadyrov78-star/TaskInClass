package org.example.service;

import org.example.models.Course;

import java.util.List;

public interface CourseService {
    void createTableCourses();
    void insertCourse(Course course);
    Course findCourseById(Long id);
    void updateCourse(Long id, Course course);
    void deleteCourse(Long id);
    List<Course> findAllCourses();
}
