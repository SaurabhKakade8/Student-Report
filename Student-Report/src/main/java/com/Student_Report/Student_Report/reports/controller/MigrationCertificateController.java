package com.Student_Report.Student_Report.reports.controller;

import com.Student_Report.Student_Report.reports.domain.MigrationCertificateRequestTO;
import com.Student_Report.Student_Report.reports.service.MigrationCertificateService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class MigrationCertificateController {

    private final MigrationCertificateService migrationCertificateService;
    @PostMapping("/migration-certificate")
    private void genrateMigrationCertificate(@RequestBody MigrationCertificateRequestTO request, HttpServletResponse response)throws Exception{
        migrationCertificateService.generateCertificate(request, response);
    }


}
