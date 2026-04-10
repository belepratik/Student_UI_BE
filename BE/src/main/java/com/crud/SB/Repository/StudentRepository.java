package com.crud.SB.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crud.SB.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    
}