package com.Student_Report.Student_Report.reports.domain;


import lombok.Data;
import java.util.List;

@Data
public class AnnualResultRequestTO {
    private String className;
    private String division;
    private Integer totalStudent;
    private Integer passedStudent;
    private Integer reExamStudent;
    private Double classPercentage;

    private List<Ranker> topRankers;
    private List<SubjectTopper> subjectToppers;
}