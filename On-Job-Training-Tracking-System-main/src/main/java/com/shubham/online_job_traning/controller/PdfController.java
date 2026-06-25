package com.shubham.online_job_traning.controller;

import java.io.File;
import java.io.FileInputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.shubham.online_job_traning.service.PdfService;

@RestController
@RequestMapping("/student")
@CrossOrigin("*")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @GetMapping("/diary/{studentId}")
    public ResponseEntity<Resource> generateDiary(@PathVariable String studentId) {

        String filePath = pdfService.generateDiaryPDF(studentId);

        try {
            File file = new File(filePath);
            InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=" + file.getName())
                    .contentType(MediaType.APPLICATION_PDF)
                    .contentLength(file.length())
                    .body(resource);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
