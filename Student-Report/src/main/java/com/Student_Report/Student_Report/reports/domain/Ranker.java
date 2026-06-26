package com.Student_Report.Student_Report.reports.domain;


import lombok.Data;

@Data
public class Ranker {
    private Integer serialNo;
    private String rank;           // प्रथम, द्वितीय, तृतीय
    private String studentName;
    private Integer totalMarks;
    private Double percentage;
}