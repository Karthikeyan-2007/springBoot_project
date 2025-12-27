package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    
    @Autowired
    private CourseRepo courseRepo;
    
    @Override
    public Course saveCourse(Course course) {
        return courseRepo.save(course);
    }
    
    @Override
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }
    
    @Override
    public Course getCourseById(Long id) {
        return courseRepo.findById(id).orElse(null);
    }
    
    @Override
    public Course updateCourse(Long id, Course course) {
        Course existingCourse = courseRepo.findById(id).orElse(null);
        if (existingCourse != null) {
            existingCourse.setCourseName(course.getCourseName());
            existingCourse.setDescription(course.getDescription());
            existingCourse.setDuration(course.getDuration());
            existingCourse.setPrice(course.getPrice());
            existingCourse.setLevel(course.getLevel());
            existingCourse.setInstructor(course.getInstructor());
            return courseRepo.save(existingCourse);
        }
        return null;
    }
    
    @Override
    public List<Course> getCoursesByInstructor(Long instructorId) {
        return courseRepo.findByInstructorInstructorId(instructorId);
    }
    
    @Override
    public List<Course> getCoursesByLevel(String level) {
        return courseRepo.findByLevel(level);
    }
}
