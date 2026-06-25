package com.Student_Report.Student_Report.reports.service;


import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;

import com.Student_Report.Student_Report.reports.templates.IdCardTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IdCardServiceImpl implements IdCardService {

    private final StudentRepository studentRepository;
    private final IdCardTemplateService idCardTemplateService;
    private final PdfUtil pdfUtil;

    @Override
    public void generateIdCard(Long studentId,
                               HttpServletResponse response) throws Exception {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        String fo = idCardTemplateService.buildFo(student);

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=id-card.pdf"
        );

        pdfUtil.buildPdf(fo, response.getOutputStream());
    }
}