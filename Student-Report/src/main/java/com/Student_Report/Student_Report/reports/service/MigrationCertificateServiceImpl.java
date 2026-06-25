package com.Student_Report.Student_Report.reports.service;
import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.domain.MigrationCertificateRequestTO;
import com.Student_Report.Student_Report.reports.templates.MigrationCertificateTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MigrationCertificateServiceImpl
        implements MigrationCertificateService {

    private final StudentRepository studentRepository;
    private final MigrationCertificateTemplateService templateService;
    private final PdfUtil pdfUtil;

    @Override
    public void generateCertificate(
            MigrationCertificateRequestTO request,
            HttpServletResponse response
    ) throws Exception {

        Student student = studentRepository
                .findById(request.getStudentId())
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        String fo = templateService.buildFo(student, request);

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=migration-certificate.pdf"
        );

        pdfUtil.buildPdf(fo, response.getOutputStream());
    }
}