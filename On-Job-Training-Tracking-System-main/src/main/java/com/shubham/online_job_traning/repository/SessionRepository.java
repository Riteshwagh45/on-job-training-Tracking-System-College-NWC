package com.shubham.online_job_traning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shubham.online_job_traning.model.Session;

public interface SessionRepository extends JpaRepository<Session, Long> {

    Session findTopByStudentIdOrderByLoginTimeDesc(Long studentId);
}
