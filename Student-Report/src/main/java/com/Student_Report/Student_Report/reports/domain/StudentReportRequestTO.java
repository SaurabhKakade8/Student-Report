package com.Student_Report.Student_Report.reports.domain;


import lombok.Data;

@Data
public class StudentReportRequestTO {
    private String department;
    private String course;
    private Integer year;
    // Add more filters as needed
}