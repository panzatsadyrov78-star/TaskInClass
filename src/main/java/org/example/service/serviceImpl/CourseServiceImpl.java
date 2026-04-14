package org.example.service.serviceImpl;

import org.example.models.Course;
import org.example.repository.CourseRepository;
import org.example.repository.repositoryImpl.CourseRepositoryImpl;
import org.example.service.CourseService;

import java.util.List;

public class CourseServiceImpl implements CourseService {
    CourseRepository courseRepository=new CourseRepositoryImpl();
    @Override
    public void createTableCourses() {
        courseRepository.createTableCourses();


    }

    @Override
    public void insertCourse(Course course) {
        courseRepository.insertCourse(course);

    }

    @Override
    public Course findCourseById(Long id) {
        return courseRepository.findCourseById(id);

    }

    @Override
    public void updateCourse(Long id, Course course) {
        courseRepository.updateCourse(id,course);

    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteCourse(id);

    }

    @Override
    public List<Course> findAllCourses() {
       return courseRepository.findAllCourses();

    }
}
