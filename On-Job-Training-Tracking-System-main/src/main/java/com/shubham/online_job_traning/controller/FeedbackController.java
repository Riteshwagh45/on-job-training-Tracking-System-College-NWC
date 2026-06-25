package com.shubham.online_job_traning.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.shubham.online_job_traning.model.Student;
import com.shubham.online_job_traning.repository.StudentRepository;

@RestController
@RequestMapping("/feedback")
@CrossOrigin("*")
public class FeedbackController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/form/{studentId}")
    public ResponseEntity<?> openFeedback(@PathVariable String studentId) {

        try {
            Student student = studentRepository.findByStudentId(studentId);

            if (student == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("Student not found");
            }

            if (student.getCompletedHours() < 120) {
                return ResponseEntity
                        .status(HttpStatus.FORBIDDEN)
                        .body("Feedback allowed only after completing 120 hours");
            }

            // ✅ LOAD PDF
            ClassPathResource pdfFile =
                    new ClassPathResource("pdfs/OJT_Annexures.pdf");

            if (!pdfFile.exists()) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("Feedback PDF not found in resources");
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=OJT_Feedback_Form.pdf"
                    )
                    .contentLength(pdfFile.contentLength())
                    .body(pdfFile);

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while downloading feedback PDF");
        }
    }
}
