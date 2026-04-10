package com.crud.SB.Service;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.crud.SB.Entity.Student;
import com.crud.SB.Exception.StudentNotFoundException;
import com.crud.SB.Repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    // @Mock
    // protected Student student;

    @InjectMocks
    protected StudentService studentService;

    @Mock
    protected StudentRepository studentRepository;

    @Test
    public void getAllStudent_shouldReturnListOfStudents() {
        Student s1 = new Student();
        s1.setId(1);
        s1.setName("Pratik");
        s1.setStudentClass(9);

        when(studentRepository.findAll()).thenReturn(List.of(s1));

        List<Student> res = studentService.getAllStudent();

        assertEquals(1, res.size());
        assertEquals("Pratik", res.get(0).getName());

    }

    @Test
    public void addStudent_shouldSaveAndReturnStudent() {

        Student student = new Student();
        student.setName("Pratik");
        student.setStudentClass(10);

        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.addStudent(student);

        assertEquals("Pratik", result.getName());

    }

    @Test
    public void getById_shouldReturnStudent_whenStudentExists() {
        Student s = new Student(1, "Pratik", 10);
        when(studentRepository.findById(1)).thenReturn(Optional.of(s));

        Student result = studentService.getById(1);

        assertEquals("Pratik", result.getName());

    }

    @Test
    public void getById_shouldThrowException_whenStudentNotFound() {
        int id = 99;
        when(studentRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> studentService.getById(id));
    }
}
