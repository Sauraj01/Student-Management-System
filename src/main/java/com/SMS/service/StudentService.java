package com.SMS.service;

import com.SMS.entity.Student;
import com.SMS.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Optional<Student> getStudentById(int id){
        return repository.findById(id);
    }

    public Student createStudent(Student student){
        return repository.save(student);
    }

    public Student updateStudent(int id, Student updatedStudent){
        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setCourse(updatedStudent.getCourse());
        existingStudent.setAddress(updatedStudent.getAddress());
        return repository.save(existingStudent);
    }

    public void deleteStudent(int id){
        repository.deleteById(id);
    }
}
