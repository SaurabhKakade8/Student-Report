package com.Student_Report.Student_Report.reports.service;


import com.Student_Report.Student_Report.reports.domain.AnnualResultRequestTO;
import com.Student_Report.Student_Report.reports.templates.AnnualResultTemplateService;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnnualResultServiceImpl implements AnnualResultService {

    private final AnnualResultTemplateService templateService;
    private final PdfUtil pdfUtil;

    @Override
    public void generateAnnualResult(AnnualResultRequestTO request, HttpServletResponse response) throws Exception {

        String foContent = templateService.buildFo(request);

        response.setContentType("application/pdf");


        String safeFileName = "Annual_Result_Class_" +
                (request.getClassName() != null ? request.getClassName().replaceAll("[^a-zA-Z0-9]", "_") : "5")
                + ".pdf";

        response.setHeader("Content-Disposition", "attachment; filename=\"" + safeFileName + "\"");

        pdfUtil.buildPdf(foContent, response.getOutputStream());
    }
}
