package com.shubham.online_job_traning.repository;

import com.shubham.online_job_traning.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    // All attendance of a student
    List<Attendance> findByStudentId(String studentId);

    // ✅ Latest attendance only (single record)
    Attendance findTopByStudentIdOrderByIdDesc(String studentId);

    boolean existsByStudentIdAndDate(String studentId, String date);

}
