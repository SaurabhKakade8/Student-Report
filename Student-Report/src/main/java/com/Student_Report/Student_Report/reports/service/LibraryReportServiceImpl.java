package com.Student_Report.Student_Report.reports.service;

import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.templates.LibraryReportTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryReportServiceImpl implements LibraryReportService {

    private final StudentRepository studentRepository;
    private final LibraryReportTemplateService libraryReportTemplateService;
    private final PdfUtil pdfUtil;

    @Override
    public void generateLibraryReport(HttpServletResponse response) throws Exception {

        List<Student> students = studentRepository.findAll();

        String fo = libraryReportTemplateService.buildFo(students);

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=library-cards.pdf"
        );

        pdfUtil.buildPdf(fo, response.getOutputStream());
    }
}