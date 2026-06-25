package com.shubham.online_job_traning.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "studentId", unique = true)
    private String studentId;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private String course;

    // ================= TEACHER MAPPING =================
    // Stores T1, T2, T3 in DB
    @Column(name = "teacherId")
    private String teacherId;

    // Used ONLY for UI (not stored in DB)
    @Transient
    private String teacherName;

    // ================= OJT DETAILS =================
    private String companyName;
    private String mentorName;
    private String mentorEmail;
    private String designation;
    private String projectName;
    private String joinDate;

    // ================= COMPLETION DETAILS =================
    @Column(length = 1000)
    private String companyOverview;

    @Column(length = 1000)
    private String projectDescription;

    private String endDate;

    @Column(length = 1000)
    private String ojtResponsibilities;

    @Column(length = 1000)
    private String learnChallenges;

    // ================= HOURS =================
    private int totalHours = 120;
    private int completedHours = 0;
    private int remainingHours = 120;
}
