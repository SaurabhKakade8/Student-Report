package com.Student_Report.Student_Report.Controller;



import com.Student_Report.Student_Report.reports.domain.AnnualResultRequestTO;

import com.Student_Report.Student_Report.reports.service.AnnualResultService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class AnnualResultController {

    private final AnnualResultService annualResultService;

    @PostMapping("/annual-result")
    public void generateAnnualResult(
            @RequestBody AnnualResultRequestTO request,
            HttpServletResponse response) throws Exception {

        annualResultService.generateAnnualResult(request, response);
    }
}