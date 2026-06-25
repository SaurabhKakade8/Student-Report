package com.Student_Report.Student_Report.reports.templates;


import com.Student_Report.Student_Report.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentReportTemplateServiceImpl implements StudentReportTemplateService {

    @Override
    public String buildFo(List<Student> students) {

        StringBuilder fo = new StringBuilder();

        fo.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                .append("<fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">")

                // Page layout
                .append("<fo:layout-master-set>")
                .append("<fo:simple-page-master master-name=\"A4\" ")
                .append("page-height=\"29.7cm\" page-width=\"21cm\" ")
                .append("margin-top=\"1cm\" margin-bottom=\"1cm\" ")
                .append("margin-left=\"1cm\" margin-right=\"1cm\">")
                .append("<fo:region-body/>")
                .append("</fo:simple-page-master>")
                .append("</fo:layout-master-set>")

                .append("<fo:page-sequence master-reference=\"A4\">")
                .append("<fo:flow flow-name=\"xsl-region-body\">")

                // Title
                .append("<fo:block font-size=\"16pt\" font-weight=\"bold\" ")
                .append("text-align=\"center\" space-after=\"12pt\" ")
                .append("color=\"#003366\">STUDENT REPORT</fo:block>")

                // Table
                .append("<fo:table border=\"1pt solid black\" ")
                .append("width=\"100%\" table-layout=\"fixed\">")
                .append("<fo:table-column column-width=\"1.5cm\"/>")
                .append("<fo:table-column column-width=\"3cm\"/>")
                .append("<fo:table-column column-width=\"4.5cm\"/>")
                .append("<fo:table-column column-width=\"3cm\"/>")
                .append("<fo:table-column column-width=\"2.5cm\"/>")
                .append("<fo:table-column column-width=\"3cm\"/>")
                .append("<fo:table-column column-width=\"2.5cm\"/>")

                .append("<fo:table-body>")
                .append(buildHeaderRow());

        for (Student s : students) {
            fo.append(buildDataRow(s));
        }

        fo.append("</fo:table-body>")
                .append("</fo:table>")
                .append("</fo:flow>")
                .append("</fo:page-sequence>")
                .append("</fo:root>");

        return fo.toString();
    }

    private String buildHeaderRow() {
        return "<fo:table-row font-weight=\"bold\" background-color=\"#003366\">"
                + cell("ID",         "#FFFFFF")
                + cell("Name",       "#FFFFFF")
                + cell("Email",      "#FFFFFF")
                + cell("Department", "#FFFFFF")
                + cell("Course",     "#FFFFFF")
                + cell("Contact",    "#FFFFFF")
                + cell("Year",       "#FFFFFF")
                + "</fo:table-row>";
    }

    private String buildDataRow(Student s) {
        return "<fo:table-row>"
                + cell(str(s.getStudentId()), null)
                + cell(escape(s.getName()), null)
                + cell(escape(s.getEmail()), null)
                + cell(escape(s.getDepartment()), null)
                + cell(escape(s.getCourse()), null)
                + cell(escape(s.getContactNumber()), null)
                + cell(str(s.getYear()), null)
                + "</fo:table-row>";
    }

    private String cell(String value, String color) {
        String colorAttr = (color != null) ? " color=\"" + color + "\"" : "";
        return "<fo:table-cell border=\"1pt solid black\" padding=\"3pt\">"
                + "<fo:block font-size=\"8pt\"" + colorAttr + ">"
                + value
                + "</fo:block>"
                + "</fo:table-cell>";
    }

    private String str(Object value) {
        return value != null ? String.valueOf(value) : "";
    }

    private String escape(String value) {
        if (value == null) return "";
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}