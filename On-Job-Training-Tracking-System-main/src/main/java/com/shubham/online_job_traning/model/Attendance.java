package com.shubham.online_job_traning.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentId;   // MCS2501
    private String date;        // student enters manually
    private String signIn;
    private String signOut;

    private String titleOfWork;

    @Column(length = 500)
    private String skillsTools;

    @Column(length = 1000)
    private String challenges;

    @Column(length = 1000)
    private String workAllotted;

    private int hours;         // auto calculated hours
    private String remark;

    public Attendance() {}

    // ---------- Getters and Setters ----------

    public Long getId() {
        return id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSignIn() {
        return signIn;
    }

    public void setSignIn(String signIn) {
        this.signIn = signIn;
    }

    public String getSignOut() {
        return signOut;
    }

    public void setSignOut(String signOut) {
        this.signOut = signOut;
    }

    public String getTitleOfWork() {
        return titleOfWork;
    }

    public void setTitleOfWork(String titleOfWork) {
        this.titleOfWork = titleOfWork;
    }

    public String getSkillsTools() {
        return skillsTools;
    }

    public void setSkillsTools(String skillsTools) {
        this.skillsTools = skillsTools;
    }

    public String getChallenges() {
        return challenges;
    }

    public void setChallenges(String challenges) {
        this.challenges = challenges;
    }

    public String getWorkAllotted() {
        return workAllotted;
    }

    public void setWorkAllotted(String workAllotted) {
        this.workAllotted = workAllotted;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
