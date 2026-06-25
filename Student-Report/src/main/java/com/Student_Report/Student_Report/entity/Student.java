package com.Student_Report.Student_Report.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "students")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String rollNumber;
    private String name;
    private String email;
    private String department;
    private String course;
    private Integer year;
    private String contactNumber;
    private String address;
    private String gender;
    private Integer age;
    private String bloodGroup;
    private String libraryCardNumber;
    private Double totalFees;
    private Double paidFees;
    private Double pendingFees;
    private String className;

}