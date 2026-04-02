package com.example.CareerApp.Repository;

import com.example.CareerApp.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, String> {

    @Query("""
        SELECT s FROM Student s
        WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR s.mobile LIKE CONCAT('%', :keyword, '%')
    """)
    List<Student> searchStudents(@Param("keyword") String keyword);

    Student findByNameAndMobile(String name, String mobile);
}

