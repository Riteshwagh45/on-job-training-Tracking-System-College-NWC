package com.shubham.online_job_traning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.model.Teacher;
import com.shubham.online_job_traning.repository.StudentRepository;
import com.shubham.online_job_traning.repository.TeacherRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    // ================= STUDENT DASHBOARD =================
    public Student getStudentDashboard(String studentId) {

        Student student = studentRepository.findByStudentId(studentId);

        if (student == null) {
            return null;
        }

        // If teacher assigned → fetch teacher NAME
        if (student.getTeacherId() != null && !student.getTeacherId().isEmpty()) {

            Optional<Teacher> teacherOpt =
                    teacherRepository.findByTeacherId(student.getTeacherId());

            if (teacherOpt.isPresent()) {
                Teacher teacher = teacherOpt.get();

                // DO NOT overwrite teacherId
                // Use transient field only for UI
                student.setTeacherName(teacher.getName());
            }
        }

        return student;
    }

    // ================= SAVE COMPLETION DETAILS (ONE TIME) =================
    public String saveCompletionDetails(Student input) {

        Student student = studentRepository.findByStudentId(input.getStudentId());

        if (student == null) {
            return "Student not found";
        }

        // Allow only after 120 hours
        if (student.getCompletedHours() < 120) {
            return "OJT not completed yet";
        }

        // Allow only once
        if (student.getCompanyOverview() != null &&
                !student.getCompanyOverview().isEmpty()) {
            return "Completion details already submitted";
        }

        student.setCompanyOverview(input.getCompanyOverview());
        student.setProjectDescription(input.getProjectDescription());
        student.setEndDate(input.getEndDate());
        student.setOjtResponsibilities(input.getOjtResponsibilities());
        student.setLearnChallenges(input.getLearnChallenges());

        studentRepository.save(student);

        return "Completion details saved successfully";
    }

    // ================= ADD STUDENT =================
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // ================= GET ALL STUDENTS (ADMIN / TEACHER) =================
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
