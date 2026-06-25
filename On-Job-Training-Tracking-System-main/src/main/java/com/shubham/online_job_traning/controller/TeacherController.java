package com.shubham.online_job_traning.controller;

import com.shubham.online_job_traning.model.Attendance;
import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.repository.AttendanceRepository;
import com.shubham.online_job_traning.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/teacher")
@CrossOrigin("*")
public class TeacherController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    // ================= STUDENTS WITH LATEST ATTENDANCE =================
    @GetMapping("/students/{teacherId}")
    public List<Map<String, Object>> getStudentsWithLatestAttendance(
            @PathVariable String teacherId) {

        List<Student> students = studentRepository.findByTeacherId(teacherId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Student s : students) {

            Attendance latest = attendanceRepository
                    .findTopByStudentIdOrderByIdDesc(s.getStudentId());

            Map<String, Object> map = new HashMap<>();
            map.put("studentId", s.getStudentId());
            map.put("name", s.getName());
            map.put("course", s.getCourse());
            map.put("completedHours", s.getCompletedHours());
            map.put("remainingHours", s.getRemainingHours());

            if (latest != null) {
                map.put("date", latest.getDate());
                map.put("signIn", latest.getSignIn());
                map.put("signOut", latest.getSignOut());
                map.put("work", latest.getWorkAllotted());
                map.put("hours", latest.getHours());
            } else {
                map.put("date", "-");
                map.put("signIn", "-");
                map.put("signOut", "-");
                map.put("work", "-");
                map.put("hours", 0);
            }

            result.add(map);
        }

        return result;
    }
}
