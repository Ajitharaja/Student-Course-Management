package com.scms.backend.service;

import com.scms.backend.exception.ApiException;
import com.scms.backend.model.Course;
import com.scms.backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private NotificationService notificationService;

    public Course addCourse(Course course) {
        Course saved = courseRepository.save(course);
        notificationService.broadcast(
                "NEW_COURSE",
                "New course added: " + saved.getCourseName()
        );
        return saved;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> ApiException.notFound("Course not found"));
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course course = getCourseById(id);
        course.setCourseName(updatedCourse.getCourseName());
        course.setInstructor(updatedCourse.getInstructor());
        course.setDuration(updatedCourse.getDuration());
        course.setDescription(updatedCourse.getDescription());
        course.setCategory(updatedCourse.getCategory());
        if (updatedCourse.getTotalModules() != null) {
            course.setTotalModules(updatedCourse.getTotalModules());
        }
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw ApiException.notFound("Course not found");
        }
        courseRepository.deleteById(id);
    }
}