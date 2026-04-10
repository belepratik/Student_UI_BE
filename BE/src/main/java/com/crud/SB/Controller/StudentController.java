package com.crud.SB.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.crud.SB.Entity.Student;
import com.crud.SB.Service.StudentService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class StudentController {

    public StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/api/students")
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }

    @PostMapping("/api/student")
    public Student saveStudent(@RequestBody Student stu){
        return studentService.addStudent(stu);
    }

    @GetMapping("/api/student/{id}")
    public Student getById(@PathVariable int id){
        return studentService.getById(id);
        
    }

}
