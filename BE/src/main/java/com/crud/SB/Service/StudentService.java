package com.crud.SB.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.crud.SB.Entity.Student;
import com.crud.SB.Exception.StudentNotFoundException;
import com.crud.SB.Repository.StudentRepository;

@Service
public class StudentService {
    public StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    
    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public Student addStudent(Student stu){
        return studentRepository.save(stu);
    }

    public Student getById(int id){
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with ID " + id));
    }
}
