package org.example;

import org.example.models.Course;
import org.example.service.CourseService;
import org.example.service.serviceImpl.CourseServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        CourseService courseService = new CourseServiceImpl();
//        courseService.createTableCourses();
//        courseService.insertCourse(new Course("CMM",2,30000));
//        System.out.println(courseService.findAllCourses());
//        System.out.println(courseService.findCourseById(1L));
//        courseService.updateCourse(4L,new Course("Java 21",9,39000));
        courseService.deleteCourse(2L);


    }
}
