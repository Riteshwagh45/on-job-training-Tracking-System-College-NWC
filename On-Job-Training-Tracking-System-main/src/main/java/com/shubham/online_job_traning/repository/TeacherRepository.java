package com.shubham.online_job_traning.repository;

import com.shubham.online_job_traning.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, String> {

    // Login
    Optional<Teacher> findByEmailAndPassword(String email, String password);

    // Optional: find by teacherId (useful for admin / dashboard)
    Optional<Teacher> findByTeacherId(String teacherId);
}
