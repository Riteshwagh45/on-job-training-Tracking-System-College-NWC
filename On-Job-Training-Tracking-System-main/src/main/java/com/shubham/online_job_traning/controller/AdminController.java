package com.shubham.online_job_traning.controller;

import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.model.Teacher;
import com.shubham.online_job_traning.repository.StudentRepository;
import com.shubham.online_job_traning.repository.TeacherRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    // ================= GET ALL STUDENTS =================
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ================= GET ALL TEACHERS =================
    @GetMapping("/teachers")
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // ================= ADD STUDENT =================
    @PostMapping("/add-student")
    public Student addStudent(@RequestBody Student student) {
        student.setCompletedHours(0);
        student.setRemainingHours(120);
        student.setTotalHours(120);
        return studentRepository.save(student);
    }

    // ================= ADD TEACHER =================
    @PostMapping("/add-teacher")
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // ================= DELETE STUDENT =================
    @DeleteMapping("/delete-student/{studentId}")
    public String deleteStudent(@PathVariable String studentId) {

        Student student = studentRepository.findByStudentId(studentId);

        if (student == null) {
            return " Student not found";
        }

        studentRepository.delete(student);
        return " Student deleted successfully";
    }

    // ================= DELETE TEACHER =================
    @DeleteMapping("/delete-teacher/{teacherId}")
    public String deleteTeacher(@PathVariable String teacherId) {

        if (!teacherRepository.existsById(teacherId)) {
            return " Teacher not found";
        }

        teacherRepository.deleteById(teacherId);
        return " Teacher deleted successfully";
    }

    // ================= ASSIGN STUDENT TO TEACHER =================
    @PostMapping("/assign")
    public String assignStudent(@RequestParam String studentId,
                                @RequestParam String teacherId) {

        Student student = studentRepository.findByStudentId(studentId);

        if (student == null) {
            return " Student not found";
        }

        student.setTeacherId(teacherId);
        studentRepository.save(student);

        return " Student assigned successfully to Teacher " + teacherId;
    }
}
