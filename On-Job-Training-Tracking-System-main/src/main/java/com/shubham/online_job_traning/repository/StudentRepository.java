package com.shubham.online_job_traning.repository;

import com.shubham.online_job_traning.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // ================= LOGIN =================
    Optional<Student> findByEmailAndPassword(String email, String password);

    // ================= STUDENT DASHBOARD =================
    Student findByStudentId(String studentId);

    // ================= TEACHER DASHBOARD =================
    List<Student> findByTeacherId(String teacherId);

}