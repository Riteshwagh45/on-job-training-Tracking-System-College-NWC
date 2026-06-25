package com.shubham.online_job_traning.controller;

import com.shubham.online_job_traning.model.Attendance;
import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.repository.AttendanceRepository;
import com.shubham.online_job_traning.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/attendance")
@CrossOrigin("*")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/add")
    public String addAttendance(@RequestBody Attendance attendance) {

        // ================= DATE VALIDATION =================
        LocalDate attendanceDate = LocalDate.parse(attendance.getDate());
        LocalDate today = LocalDate.now();

        if (attendanceDate.isAfter(today)) {
            return "Future date not allowed";
        }

        if (attendanceDate.isBefore(today.minusDays(2))) {
            return "Attendance allowed only for last 2 days";
        }

        // ================= DUPLICATE CHECK =================
        boolean exists =
                attendanceRepository.existsByStudentIdAndDate(
                        attendance.getStudentId(),
                        attendance.getDate()
                );

        if (exists) {
            return "Attendance already submitted for this date";
        }

        // ================= TIME CALCULATION =================
        LocalTime inTime = LocalTime.parse(attendance.getSignIn());
        LocalTime outTime = LocalTime.parse(attendance.getSignOut());

        long hours = Duration.between(inTime, outTime).toHours();

        if (hours <= 0) {
            return "Invalid Time Range";
        }

        if (hours > 10) {
            return "Maximum 10 hours allowed per day";
        }

        // ================= STUDENT CHECK =================
        Student student =
                studentRepository.findByStudentId(attendance.getStudentId());

        if (student == null) {
            return "Student not found";
        }

        if (student.getCompletedHours() >= 120) {
            return "OJT already completed (120 hours)";
        }

        int newCompleted = student.getCompletedHours() + (int) hours;

        if (newCompleted > 120) {
            hours = 120 - student.getCompletedHours();
            newCompleted = 120;
        }

        attendance.setHours((int) hours);

        attendanceRepository.save(attendance);

        student.setCompletedHours(newCompleted);
        student.setRemainingHours(120 - newCompleted);

        studentRepository.save(student);

        return "Attendance Saved Successfully (" + hours + " hrs)";
    }
}
