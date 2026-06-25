package com.Student_Report.Student_Report.reports.service;



import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.templates.StudentReportTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentReportServiceImpl implements StudentReportService {

    private final StudentRepository studentRepository;
    private final StudentReportTemplateService studentReportTemplateService;
    private final  PdfUtil pdfUtil;

    @Override
    public void generateStudentReport(HttpServletResponse response) throws Exception {

        List<Student> students = studentRepository.findAll();

        String fo = studentReportTemplateService.buildFo(students);

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=students-report.pdf"
        );

        pdfUtil.buildPdf(fo, response.getOutputStream());
    }
}