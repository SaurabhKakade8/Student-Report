package com.Student_Report.Student_Report.reports.templates;


import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.config.SchoolProperties;
import com.Student_Report.Student_Report.reports.domain.LeavingCertificateRequestTO;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class LeavingCertificateTemplateServiceImpl implements LeavingCertificateTemplateService {

    private final SchoolProperties schoolProperties;
    private final PdfUtil pdfUtil;

    @Override
    public String buildFo(Student student, LeavingCertificateRequestTO request) {

        String logoBase64 = pdfUtil.imageToBase64(schoolProperties.getLogo());
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        boolean isDuplicate = "DUPLICATE".equalsIgnoreCase(request.getIsDuplicate());

        StringBuilder fo = new StringBuilder();

        fo.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                .append("<fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">")

                // ── Page Layout ──
                .append("<fo:layout-master-set>")
                .append("<fo:simple-page-master master-name=\"A4\" ")
                .append("page-height=\"29.7cm\" page-width=\"21cm\" ")
                .append("margin=\"1.5cm\">")
                .append("<fo:region-body/>")
                .append("</fo:simple-page-master>")
                .append("</fo:layout-master-set>")

                .append("<fo:page-sequence master-reference=\"A4\">")
                .append("<fo:flow flow-name=\"xsl-region-body\">")

                // ── Outer Border Box ──
                .append("<fo:block-container border=\"1.5pt solid #000000\" padding=\"0pt\">")

                // ── Header ──
                .append(buildLCHeader(logoBase64))

                // ── DUPLICATE + LEAVING CERTIFICATE Title ──
                .append(buildLCTitle(isDuplicate))

                // ── LC No and GR No ──
                .append(buildLCNumbers(request))

                // ── Fields Table ──
                .append(buildFieldsTable(student))

                // ── Certification Text ──
                .append(buildCertificationText())

                // ── Signature Row ──
                .append(buildSignatureRow(today))

                // ── Footer Note ──
                .append(buildFooterNote())

                .append("</fo:block-container>")

                .append("</fo:flow>")
                .append("</fo:page-sequence>")
                .append("</fo:root>");

        return fo.toString();
    }

    private String buildLCHeader(String logoBase64) {
        return
                "<fo:table width=\"100%\" table-layout=\"fixed\" "
                        + "border-bottom=\"1pt solid #000000\">"
        + "<fo:table-column column-width=\"3cm\"/>"
                + "<fo:table-column column-width=\"15cm\"/>"
                + "<fo:table-body><fo:table-row>"

                // Logo
                + "<fo:table-cell display-align=\"center\" padding=\"8pt\">"
                + "<fo:block text-align=\"center\">"
                + (logoBase64.isEmpty() ? "" :
                "<fo:external-graphic src=\"" + logoBase64 + "\" "
                        + "content-height=\"2.8cm\" content-width=\"2.8cm\" scaling=\"uniform\"/>")
                + "</fo:block>"
                + "</fo:table-cell>"

                // School Info
                + "<fo:table-cell display-align=\"center\" text-align=\"center\" padding=\"8pt\">"
                + "<fo:block font-size=\"10pt\" font-weight=\"bold\">"
                + escape(schoolProperties.getTrustName())
                + "</fo:block>"
                + "<fo:block font-size=\"16pt\" font-weight=\"bold\" space-before=\"2pt\">"
                + escape(schoolProperties.getName())
                + "</fo:block>"
                + "<fo:block font-size=\"8pt\" space-before=\"4pt\">"
                + escape(schoolProperties.getAddress())
                + "</fo:block>"
                + "<fo:block font-size=\"8pt\" space-before=\"2pt\">"
                + "Registration No :- " + escape(schoolProperties.getRegistrationNo())
                + "</fo:block>"
                + "<fo:block font-size=\"8pt\" space-before=\"2pt\">"
                + "Medium :- " + escape(schoolProperties.getMedium())
                + "</fo:block>"
                + "<fo:block font-size=\"8pt\" space-before=\"2pt\">"
                + "Board :- " + escape(schoolProperties.getBoard())
                + "</fo:block>"
                + "<fo:block font-size=\"8pt\" space-before=\"2pt\">"
                + "Email :- " + escape(schoolProperties.getEmail())
                + " | Contact No :- " + escape(schoolProperties.getPhone())
                + "</fo:block>"
                + "</fo:table-cell>"

                + "</fo:table-row></fo:table-body></fo:table>";
    }

    private String buildLCTitle(boolean isDuplicate) {
        return
                "<fo:table width=\"100%\" table-layout=\"fixed\" "
                        + "border-bottom=\"2pt solid #000000\">"
              + "<fo:table-column column-width=\"4cm\"/>"
                + "<fo:table-column column-width=\"14cm\"/>"
                + "<fo:table-body><fo:table-row>"

                // DUPLICATE label (left, red)
                + "<fo:table-cell display-align=\"center\" padding=\"4pt\">"
                + "<fo:block font-size=\"11pt\" font-weight=\"bold\" color=\"#CC0000\">"
                + (isDuplicate ? "DUPLICATE" : "")
                + "</fo:block>"
                + "</fo:table-cell>"

                // LEAVING CERTIFICATE (center, large bold)
                + "<fo:table-cell display-align=\"center\" text-align=\"center\" padding=\"6pt\">"
                + "<fo:block font-size=\"16pt\" font-weight=\"bold\" color=\"#000000\">"
                + "LEAVING CERTIFICATE"
                + "</fo:block>"
                + "</fo:table-cell>"

                + "</fo:table-row></fo:table-body></fo:table>";
    }

    private String buildLCNumbers(LeavingCertificateRequestTO request) {
        return
                "<fo:table width=\"100%\" table-layout=\"fixed\" "
                        + "border-bottom=\"1pt solid #000000\">"
                + "<fo:table-column column-width=\"9cm\"/>"
                + "<fo:table-column column-width=\"9cm\"/>"
                + "<fo:table-body><fo:table-row>"
                + "<fo:table-cell padding=\"4pt 8pt\">"
                + "<fo:block font-size=\"9pt\">"
                + "<fo:inline font-weight=\"bold\">LC No.: </fo:inline>"
                + escape(request.getLcNo() != null ? request.getLcNo() : "0")
                + "</fo:block>"
                + "</fo:table-cell>"
                + "<fo:table-cell padding=\"4pt 8pt\" text-align=\"right\">"
                + "<fo:block font-size=\"9pt\">"
                + "<fo:inline font-weight=\"bold\">G. R. No.: </fo:inline>"
                + escape(request.getGrNo() != null ? request.getGrNo() : "")
                + "</fo:block>"
                + "</fo:table-cell>"
                + "</fo:table-row></fo:table-body></fo:table>";
    }

    private String buildFieldsTable(Student student) {
        StringBuilder t = new StringBuilder();

        t.append("<fo:table width=\"100%\" table-layout=\"fixed\">")
                .append("<fo:table-column column-width=\"0.8cm\"/>") // No.
                .append("<fo:table-column column-width=\"7cm\"/>")   // Label
                .append("<fo:table-column column-width=\"10.2cm\"/>") // Value
                .append("<fo:table-body>");

        // Each row: No | Label | Value
        t.append(lcRow("1.",  "UID No.",                         ""))
                .append(lcRow("2.",  "Name of the Pupil in Full",       escape(student.getName())))
                .append(lcRow("3.",  "Father's Name",                   ""))
                .append(lcRow("4.",  "Mother's Name",                   ""))
                .append(lcRow("5.",  "Mother Tongue",                   ""))
                .append(lcRow("6.",  "Nationality",                     "INDIAN"))
                .append(lcRow("7.",  "Religion &amp; Caste",            ""))
                .append(lcRow("8.",  "Place of Birth",                  ""))
                .append(lcRow("9.",  "Date of Birth (in figures)\nDate of Birth (in words)",
                        ""))
                .append(lcRow("10.", "Last College Attended",           ""))
                .append(lcRow("11.", "Admission Date and Standard",     ""))
                .append(lcRow("12.", "Progress",                        "VERY GOOD"))
                .append(lcRow("13.", "Conduct",                         "GOOD"))
                .append(lcRow("14.", "Date of Leaving the College",     ""))
                .append(lcRow("15.", "Standard in which studying\nSince when(in words)", ""))
                .append(lcRow("16.", "Reason for Leaving the College",  ""))
                .append(lcRow("17.", "Remarks",                         ""));

        t.append("</fo:table-body></fo:table>");

        return t.toString();
    }

    private String lcRow(String no, String label, String value) {
        // Handle multi-line labels
        String labelBlock = "";
        for (String line : label.split("\n")) {
            labelBlock += "<fo:block font-size=\"9pt\" font-weight=\"bold\">"
                    + line + "</fo:block>";
        }

        return
                "<fo:table-row border-bottom=\"0.5pt solid #CCCCCC\">"
                        + "<fo:table-cell padding=\"3pt 4pt\" border-right=\"0.5pt solid #CCCCCC\">"
                        + "<fo:block font-size=\"9pt\" font-weight=\"bold\">" + no + "</fo:block>"
                        + "</fo:table-cell>"
                        + "<fo:table-cell padding=\"3pt 4pt\" border-right=\"0.5pt solid #CCCCCC\">"
                        + labelBlock
                        + "</fo:table-cell>"
                        + "<fo:table-cell padding=\"3pt 4pt\">"
                        + "<fo:block font-size=\"9pt\">" + value + "</fo:block>"
                        + "</fo:table-cell>"
                        + "</fo:table-row>";
    }

    private String buildCertificationText() {
        return
                "<fo:block text-align=\"center\" font-size=\"8pt\" "
                        + "font-style=\"italic\" space-before=\"8pt\" space-after=\"8pt\" "
                        + "padding=\"4pt\">"
                        + "Certified that the above information is in accordance with the College register"
                        + "</fo:block>";
    }

    private String buildSignatureRow(String today) {
        return
                "<fo:block space-before=\"20pt\" padding=\"4pt 8pt\">"
                        + "<fo:table width=\"100%\" table-layout=\"fixed\">"
                        + "<fo:table-column column-width=\"4.5cm\"/>"
                        + "<fo:table-column column-width=\"4.5cm\"/>"
                        + "<fo:table-column column-width=\"4.5cm\"/>"
                        + "<fo:table-column column-width=\"4.5cm\"/>"
                        + "<fo:table-body><fo:table-row>"

                        // Date
                        + "<fo:table-cell>"
                        + "<fo:block font-size=\"9pt\" font-weight=\"bold\">"
                        + "Date: " + today
                        + "</fo:block>"
                        + "</fo:table-cell>"

                        // Clerk
                        + signCell("Clerk")

                        // Class Teacher
                        + signCell("Class Teacher")

                        // Principal
                        + signCell("Principal")

                        + "</fo:table-row></fo:table-body></fo:table>"
                        + "</fo:block>";
    }

    private String signCell(String label) {
        return
                "<fo:table-cell text-align=\"center\">"
                        + "<fo:block font-size=\"9pt\" font-weight=\"bold\">"
                        + label
                        + "</fo:block>"
                        + "</fo:table-cell>";
    }

    private String buildFooterNote() {
        return
                "<fo:block font-size=\"7pt\" font-style=\"italic\" "
                        + "text-align=\"center\" border-top=\"1pt solid #000000\" "
                        + "padding-top=\"4pt\" padding-left=\"8pt\" padding-right=\"8pt\" "
                        + "space-before=\"8pt\">"
                        + "No change in any entry in this certificate shall be made except by the authority "
                        + "issuing it. Any infringement of this requirement is liable to involve the imposition "
                        + "of penalty. Such as that of restriction. "
                        + "(Prescribed by Rule 17 in chapter II, sec III of Grant - in aid - Code)"
                        + "</fo:block>";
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