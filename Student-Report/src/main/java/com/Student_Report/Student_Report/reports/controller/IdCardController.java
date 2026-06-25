package com.Student_Report.Student_Report.reports.controller;



import com.Student_Report.Student_Report.reports.service.IdCardService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class IdCardController {

    private final IdCardService idCardService;

    @GetMapping("/id-card")
    public void generateIdCard(
            @RequestParam Long studentId,
            HttpServletResponse response) throws Exception {

        idCardService.generateIdCard(studentId, response);
    }
}