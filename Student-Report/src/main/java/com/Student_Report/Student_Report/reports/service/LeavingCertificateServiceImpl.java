package com.Student_Report.Student_Report.reports.service;


import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.domain.LeavingCertificateRequestTO;
import com.Student_Report.Student_Report.reports.templates.LeavingCertificateTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeavingCertificateServiceImpl implements LeavingCertificateService {

    private final StudentRepository studentRepository;
    private final LeavingCertificateTemplateService lcTemplateService;
    private final PdfUtil pdfUtil;



    public void generateLC(LeavingCertificateRequestTO request,
                           HttpServletResponse response) throws Exception {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        String fo = lcTemplateService.buildFo(student, request);

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=leaving-certificate.pdf"
        );

        pdfUtil.buildPdf(fo, response.getOutputStream());
    }
}