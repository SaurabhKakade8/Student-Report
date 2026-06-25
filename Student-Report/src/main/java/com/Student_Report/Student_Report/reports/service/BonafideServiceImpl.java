package com.Student_Report.Student_Report.reports.service;

import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.templates.BonafideTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BonafideServiceImpl implements BonafideService {

    private final StudentRepository studentRepository;
    private final BonafideTemplateService templateService;
    private final PdfUtil pdfUtil;

    @Override
    public void generateBonafide(Long studentId, HttpServletResponse response) throws Exception {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        String fo = templateService.buildFo(student);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=bonafide.pdf");

        pdfUtil.buildPdf(fo, response.getOutputStream());
    }
}