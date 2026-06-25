package com.Student_Report.Student_Report.reports.controller;

import com.Student_Report.Student_Report.reports.service.BonafideService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class BonafideController {

    private final BonafideService bonafideService;

    @PostMapping("/bonafide")
    public void generateBonafide(@RequestParam Long studentId,
                                 HttpServletResponse response) throws Exception {
        bonafideService.generateBonafide(studentId, response);
    }
}