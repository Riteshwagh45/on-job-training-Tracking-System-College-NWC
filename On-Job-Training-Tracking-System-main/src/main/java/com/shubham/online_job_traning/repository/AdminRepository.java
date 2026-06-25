package com.shubham.online_job_traning.repository;

import com.shubham.online_job_traning.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, String> {

    Optional<Admin> findByEmailAndPassword(String email, String password);
}
