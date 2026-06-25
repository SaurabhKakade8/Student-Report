package com.Student_Report.Student_Report.reports.controller;

import com.Student_Report.Student_Report.reports.domain.LeavingCertificateRequestTO;
import com.Student_Report.Student_Report.reports.service.LeavingCertificateService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class LeavingCertificateController {

    private final LeavingCertificateService leavingCertificateService;

    @PostMapping("/leaving-certificate")
    public void generateLC(
            @RequestBody LeavingCertificateRequestTO request,
            HttpServletResponse response) throws Exception {
        leavingCertificateService.generateLC(request, response);
    }

}