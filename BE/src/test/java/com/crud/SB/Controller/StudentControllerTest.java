package com.crud.SB.Controller;

import com.crud.SB.Entity.Student;
import com.crud.SB.Exception.StudentNotFoundException;
import com.crud.SB.Service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllStudents_shouldReturn200AndStudentList() throws Exception {
        Student student = new Student();
        student.setId(1);
        student.setName("Pratik");
        student.setStudentClass(10);

        when(studentService.getAllStudent())
                .thenReturn(List.of(student));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Pratik"));
    }

    @Test
    void saveStudent_shouldReturnSavedStudent() throws Exception {
        Student student = new Student();
        student.setName("Pratik");
        student.setStudentClass(10);

        when(studentService.addStudent(student)).thenReturn(student);

        mockMvc.perform(post("/api/student")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pratik"));
    }

    @Test
    void getStudentById_shouldReturnStudent_whenFound() throws Exception {
        Student student = new Student();
        student.setId(1);
        student.setName("Pratik");
        student.setStudentClass(10);

        when(studentService.getById(1)).thenReturn(student);

        mockMvc.perform(get("/api/student/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pratik"));
    }

    @Test
    void getStudentById_shouldReturn404_whenNotFound() throws Exception {
        when(studentService.getById(99))
                .thenThrow(new StudentNotFoundException("Student not found"));

        mockMvc.perform(get("/api/student/99"))
                .andExpect(status().isNotFound());
    }
}