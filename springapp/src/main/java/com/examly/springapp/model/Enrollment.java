package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Enrollment{
    @Id
    private Long enrollmentId;
    @ManyToOne
    private Course courseId;
    @ManyToOne
    private Student studentId;

    public Enrollment(){
        //
    }

    public Long getEnrollmentId(){
        return enrollmentId;
    }
    public void setEnrollmentId(Long enrollmentId){
        this.enrollmentId = enrollmentId;
    }
    public Course getCourseId(){
        return courseId;
    }
    public void setCourseId(Course courseId){
        this.courseId = courseId;
    }
    public Student getStudentId(){
        return studentId;
    }
    public void setStudentId(Student studentId){
        this.studentId = studentId;
    }
}