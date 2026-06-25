package com.shubham.online_job_traning.controller;

import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.model.Teacher;
import com.shubham.online_job_traning.model.Admin;

import com.shubham.online_job_traning.repository.StudentRepository;
import com.shubham.online_job_traning.repository.TeacherRepository;
import com.shubham.online_job_traning.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private AdminRepository adminRepository;

    // ================= ROLE BASED LOGIN =================
    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String email,
                                     @RequestParam String password,
                                     @RequestParam String role) {

        Map<String, String> response = new HashMap<>();

        // ================= STUDENT LOGIN =================
        if ("STUDENT".equalsIgnoreCase(role)) {

            Optional<Student> student =
                    studentRepository.findByEmailAndPassword(email, password);

            if (student.isPresent()) {
                response.put("status", "SUCCESS");
                response.put("role", "STUDENT");
                response.put("name", student.get().getName());
                response.put("studentId", student.get().getStudentId());
                return response;
            }

        }

        // ================= TEACHER LOGIN =================
        else if ("TEACHER".equalsIgnoreCase(role)) {

            Optional<Teacher> teacher =
                    teacherRepository.findByEmailAndPassword(email, password);

            if (teacher.isPresent()) {
                response.put("status", "SUCCESS");
                response.put("role", "TEACHER");
                response.put("teacherId", teacher.get().getTeacherId());
                response.put("teacherName", teacher.get().getName());
                return response;
            }
        }

        else if ("ADMIN".equalsIgnoreCase(role)) {

            Optional<Admin> admin =
                    adminRepository.findByEmailAndPassword(email, password);

            if (admin.isPresent()) {
                response.put("status", "SUCCESS");
                response.put("role", "ADMIN");
                response.put("name", admin.get().getName());
                response.put("id", admin.get().getAdminId());
                return response;
            }
        }

        response.put("status", "INVALID");
        return response;
    }
}
