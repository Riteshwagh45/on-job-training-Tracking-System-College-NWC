package com.shubham.online_job_traning.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.shubham.online_job_traning.model.Attendance;
import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.repository.AttendanceRepository;
import com.shubham.online_job_traning.service.StudentService;

@RestController
@RequestMapping("/student")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private AttendanceRepository attendanceRepository;

    // ================= STUDENT DASHBOARD =================
    // API: http://localhost:8080/student/dashboard/MCS2501
    @GetMapping("/dashboard/{studentId}")
    public Student getDashboard(@PathVariable String studentId) {
        return studentService.getStudentDashboard(studentId);
    }

    // ================= ADD STUDENT (ADMIN) =================
    // API: http://localhost:8080/student/add
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    // ================= GET ALL STUDENTS (ADMIN) =================
    // API: http://localhost:8080/student
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // ================= SAVE OJT DETAILS (ONE TIME) =================
    // API: http://localhost:8080/student/ojt-details
    @PostMapping("/ojt-details")
    public String saveOjtDetails(@RequestBody Student input) {

        Student student = studentService.getStudentDashboard(input.getStudentId());

        if (student == null) {
            return "Student not found";
        }

        // Allow only once
        if (student.getCompanyName() != null && !student.getCompanyName().isEmpty()) {
            return "OJT details already submitted";
        }

        student.setCompanyName(input.getCompanyName());
        student.setMentorName(input.getMentorName());
        student.setMentorEmail(input.getMentorEmail());
        student.setDesignation(input.getDesignation());
        student.setProjectName(input.getProjectName());
        student.setJoinDate(input.getJoinDate());

        studentService.addStudent(student);
        return "OJT details saved successfully";
    }

    // ================= SAVE COMPLETION DETAILS (AFTER 120 HOURS) =================
    // API: http://localhost:8080/student/completion-details
    @PostMapping("/completion-details")
    public String saveCompletionDetails(@RequestBody Student input) {
        return studentService.saveCompletionDetails(input);
    }

    // ================= VIEW FULL STUDENT DETAILS =================
    // USED BY:
    // 1. Student View Button
    // 2. Teacher Dashboard View Button
    //
    // API: http://localhost:8080/student/full-details/MCS2501
    @GetMapping("/full-details/{studentId}")
    public Map<String, Object> getFullStudentDetails(@PathVariable String studentId) {

        Student student = studentService.getStudentDashboard(studentId);

        if (student == null) {
            throw new RuntimeException("Student not found");
        }

        List<Attendance> attendanceList =
                attendanceRepository.findByStudentId(studentId);

        Map<String, Object> response = new HashMap<>();
        response.put("student", student);
        response.put("attendance", attendanceList);

        return response;
    }
}
