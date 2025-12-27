package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Student;
import com.examly.springapp.repository.StudentRepo;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    
    @Autowired
    private StudentRepo studentRepo;
    
    @Override
    public Student saveStudent(Student student) {
        return studentRepo.save(student);
    }
    
    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
    
    @Override
    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }
    
    @Override
    public Student updateStudent(Long id, Student student) {
        Student existingStudent = studentRepo.findById(id).orElse(null);
        if (existingStudent != null) {
            existingStudent.setStudentName(student.getStudentName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setPhoneNumber(student.getPhoneNumber());
            existingStudent.setAddress(student.getAddress());
            return studentRepo.save(existingStudent);
        }
        return null;
    }
    
    @Override
    public Student getStudentByEmail(String email) {
        return studentRepo.findByEmail(email);
    }
}
