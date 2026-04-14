package org.example.repository.repositoryImpl;

import org.example.config.DataConfig;
import org.example.models.Course;
import org.example.repository.CourseRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryImpl implements CourseRepository {
    private final Connection connection= DataConfig.getConnection();
    @Override
    public void createTableCourses() {
        try {
            Statement statement = connection.createStatement();
            statement.executeUpdate("create table courses(" +
                    "id serial primary key, " +
                    "title varchar," +
                    "duration integer," +
                    "price integer)");
        } catch (Exception e) {
            System.out.println(e.getMessage());


        }
    }

    @Override
    public void insertCourse(Course course) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "insert into courses(title,duration,price) values(?,?,?)");
            preparedStatement.setString(1, course.getTitle());
            preparedStatement.setInt(2, course.getDuration());
            preparedStatement.setInt(3, course.getPrice());
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Course findCourseById(Long id) {
        Course course = null;

        try {
            PreparedStatement preparedStatement =
                    connection.prepareStatement("SELECT * FROM courses WHERE id = ?");

            preparedStatement.setLong(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                course = new Course();
                course.setId(resultSet.getLong("id"));
                course.setTitle(resultSet.getString("title"));
                course.setDuration(resultSet.getInt("duration"));
                course.setPrice(resultSet.getInt("price"));

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return course;

    }

    @Override
    public void updateCourse(Long id, Course course) {
            try {
                PreparedStatement preparedStatement = connection.prepareStatement(
                        "update courses set title=?, duration=?, price=? where id=?");
                preparedStatement.setString(1, course.getTitle());
                preparedStatement.setInt(2, course.getDuration());
                preparedStatement.setInt(3, course.getPrice());
                preparedStatement.setLong(4, id);
                preparedStatement.executeUpdate();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

    }

    @Override
    public void deleteCourse(Long id) {
        try{
        PreparedStatement preparedStatement=connection.prepareStatement(
                "delete from courses where id=?");
        preparedStatement.setLong(1,id);
        preparedStatement.executeUpdate();

    } catch (Exception e) {
        System.out.println(e.getMessage());
        }
    }

    
    @Override
    public List<Course> findAllCourses() {
        String sql = "select * from courses";
        List<Course> courses = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Course course = new Course();
                course.setId(resultSet.getLong("id"));
                course.setTitle(resultSet.getString("title"));
                course.setDuration(resultSet.getInt("duration"));
                course.setPrice(resultSet.getInt("price"));
                courses.add(course);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return courses;
    }
}
