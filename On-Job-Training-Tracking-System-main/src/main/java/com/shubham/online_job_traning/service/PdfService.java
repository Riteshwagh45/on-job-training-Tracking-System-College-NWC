package com.shubham.online_job_traning.service;

import com.shubham.online_job_traning.model.Attendance;
import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.model.Teacher;
import com.shubham.online_job_traning.repository.AttendanceRepository;
import com.shubham.online_job_traning.repository.StudentRepository;
import com.shubham.online_job_traning.repository.TeacherRepository;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.util.List;

@Service
public class PdfService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    public String generateDiaryPDF(String studentId) {

        Student student = studentRepository.findByStudentId(studentId);
        List<Attendance> records = attendanceRepository.findByStudentId(studentId);

        // 🔒 Allow PDF only after 120 hours
        if (student == null || student.getCompletedHours() < 120) {
            return "NOT_COMPLETED";
        }

        String filePath = "D:/OJT_DIARY_" + studentId + ".pdf";

        try {
            // ✅ LANDSCAPE PAGE (MOST IMPORTANT FIX)
            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // ===== FONTS =====
            Font titleFont  = new Font(Font.FontFamily.HELVETICA, 15, Font.BOLD);
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 9);

            // ================= TITLE =================
            Paragraph title = new Paragraph("ONLINE JOB TRAINING (OJT) REPORT", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(15);
            document.add(title);

            // ================= TEACHER NAME =================
            String teacherName = "-";
            if (student.getTeacherId() != null) {
                teacherName = teacherRepository
                        .findByTeacherId(student.getTeacherId())
                        .map(Teacher::getName)
                        .orElse("-");
            }

            // ================= STUDENT INFO =================
            document.add(new Paragraph("Student Information", headerFont));
            document.add(new Paragraph("Student ID : " + student.getStudentId(), normalFont));
            document.add(new Paragraph("Name       : " + student.getName(), normalFont));
            document.add(new Paragraph("Course     : " + student.getCourse(), normalFont));
            document.add(new Paragraph("Teacher    : " + teacherName, normalFont));
            document.add(new Paragraph("Completed  : " + student.getCompletedHours() + " / 120", normalFont));
            document.add(Chunk.NEWLINE);

            // ================= OJT DETAILS =================
            document.add(new Paragraph("OJT Details", headerFont));
            document.add(new Paragraph("Company Name : " + val(student.getCompanyName()), normalFont));
            document.add(new Paragraph("Mentor Name  : " + val(student.getMentorName()), normalFont));
            document.add(new Paragraph("Mentor Email : " + val(student.getMentorEmail()), normalFont));
            document.add(new Paragraph("Designation  : " + val(student.getDesignation()), normalFont));
            document.add(new Paragraph("Project Name : " + val(student.getProjectName()), normalFont));
            document.add(new Paragraph("Join Date    : " + val(student.getJoinDate()), normalFont));
            document.add(Chunk.NEWLINE);

            // ================= ATTENDANCE TABLE =================
            document.add(new Paragraph("Daily Attendance Records", headerFont));
            document.add(Chunk.NEWLINE);

            PdfPTable table = new PdfPTable(9);
            table.setWidthPercentage(100);

            // ✅ COLUMN WIDTHS (NEAT FIT)
            table.setWidths(new float[]{
                    9f,  // Date
                    6f,  // Sign In
                    6f,  // Sign Out
                    5f,  // Hours
                    9f,  // Title
                    9f,  // Skills
                    14f, // Challenges
                    16f, // Description
                    8f   // Remark
            });

            addHeader(table, "Date");
            addHeader(table, "Sign In");
            addHeader(table, "Sign Out");
            addHeader(table, "Hours");
            addHeader(table, "Title");
            addHeader(table, "Skills");
            addHeader(table, "Challenges");
            addHeader(table, "Description");
            addHeader(table, "Remark");

            for (Attendance a : records) {
                table.addCell(data(val(a.getDate())));
                table.addCell(data(val(a.getSignIn())));
                table.addCell(data(val(a.getSignOut())));
                table.addCell(data(String.valueOf(a.getHours())));
                table.addCell(data(val(a.getTitleOfWork())));
                table.addCell(data(val(a.getSkillsTools())));
                table.addCell(data(val(a.getChallenges())));
                table.addCell(data(val(a.getWorkAllotted())));
                table.addCell(data(val(a.getRemark())));
            }

            document.add(table);
            document.add(Chunk.NEWLINE);

            // ================= COMPLETION DETAILS =================
            document.add(new Paragraph("OJT Completion Details", headerFont));
            document.add(new Paragraph("Company Overview:", normalFont));
            document.add(new Paragraph(val(student.getCompanyOverview()), normalFont));
            document.add(Chunk.NEWLINE);

            document.add(new Paragraph("Project Description:", normalFont));
            document.add(new Paragraph(val(student.getProjectDescription()), normalFont));
            document.add(Chunk.NEWLINE);

            document.add(new Paragraph("Responsibilities:", normalFont));
            document.add(new Paragraph(val(student.getOjtResponsibilities()), normalFont));
            document.add(Chunk.NEWLINE);

            document.add(new Paragraph("Learn & Challenges:", normalFont));
            document.add(new Paragraph(val(student.getLearnChallenges()), normalFont));
            document.add(Chunk.NEWLINE);

            document.add(new Paragraph("End Date : " + val(student.getEndDate()), normalFont));

            document.close();
            return filePath;

        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR";
        }
    }

    // ================= HEADER CELL =================
    private void addHeader(PdfPTable table, String text) {
        Font font = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD);
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setPadding(5);
        table.addCell(cell);
    }

    // ================= DATA CELL =================
    private PdfPCell data(String text) {
        Font font = new Font(Font.FontFamily.HELVETICA, 9);
        PdfPCell cell = new PdfPCell(new Phrase(text == null ? "-" : text, font));
        cell.setVerticalAlignment(Element.ALIGN_TOP);
        cell.setPadding(4);
        return cell;
    }

    private String val(Object s) {
        return (s == null) ? "-" : s.toString();
    }
}
