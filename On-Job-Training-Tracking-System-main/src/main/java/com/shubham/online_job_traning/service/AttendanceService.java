package com.shubham.online_job_traning.service;

import com.shubham.online_job_traning.model.Attendance;
import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.repository.AttendanceRepository;
import com.shubham.online_job_traning.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    public String addAttendance(Attendance attendance) {

        // Save attendance record
        attendanceRepository.save(attendance);

        // Update student progress
        Student student = studentRepository.findByStudentId(attendance.getStudentId());

        int completed = student.getCompletedHours() + attendance.getHours();
        student.setCompletedHours(completed);
        student.setRemainingHours(120 - completed);

        studentRepository.save(student);

        return "Attendance Added Successfully";
    }
}
