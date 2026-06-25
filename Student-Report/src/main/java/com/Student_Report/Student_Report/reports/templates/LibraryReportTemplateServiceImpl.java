package com.Student_Report.Student_Report.reports.templates;

import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.config.SchoolProperties;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryReportTemplateServiceImpl implements LibraryReportTemplateService {

    private final SchoolProperties schoolProperties;
    private final PdfUtil pdfUtil;

    @Override
    public String buildFo(List<Student> students) {

        String logoBase64 = pdfUtil.imageToBase64(schoolProperties.getLogo());

        StringBuilder fo = new StringBuilder();

        fo.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                .append("<fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">")

                // ── Page Layout ──
                .append("<fo:layout-master-set>")
                .append("<fo:simple-page-master master-name=\"A4\" ")
                .append("page-height=\"29.7cm\" page-width=\"21cm\" ")
                .append("margin-top=\"0.8cm\" margin-bottom=\"1cm\" ")
                .append("margin-left=\"1cm\" margin-right=\"1cm\">")
                .append("<fo:region-body margin-top=\"5cm\" margin-bottom=\"1cm\"/>")
                .append("<fo:region-before extent=\"5cm\"/>")
                .append("<fo:region-after extent=\"1cm\"/>")
                .append("</fo:simple-page-master>")
                .append("</fo:layout-master-set>")

                .append("<fo:page-sequence master-reference=\"A4\">")

                // ── HEADER (static — repeats every page) ──
                .append("<fo:static-content flow-name=\"xsl-region-before\">")
                .append(buildHeader(logoBase64))
                .append("</fo:static-content>")

                // ── FOOTER ──
                .append("<fo:static-content flow-name=\"xsl-region-after\">")
                .append(buildFooter())
                .append("</fo:static-content>")

                // ── BODY ──
                .append("<fo:flow flow-name=\"xsl-region-body\">")
                .append(buildTableTitle())
                .append(buildTable(students))
                .append("<fo:block id=\"last-page\"/>")
                .append("</fo:flow>")

                .append("</fo:page-sequence>")
                .append("</fo:root>");

        return fo.toString();
    }

    // ── Header — matches your PDF exactly ──
    private String buildHeader(String logoBase64) {
        return
                "<fo:block-container border=\"1pt solid #CCCCCC\" "
                        + "padding=\"8pt\" background-color=\"#FFFFFF\">"
                        + "<fo:table width=\"100%\" table-layout=\"fixed\">"
                        + "<fo:table-column column-width=\"2.5cm\"/>"
                        + "<fo:table-column column-width=\"15.5cm\"/>"
                        + "<fo:table-body><fo:table-row>"

                        // Logo cell
                        + "<fo:table-cell display-align=\"center\">"
                        + "<fo:block text-align=\"center\">"
                        + (logoBase64.isEmpty() ? "" :
                        "<fo:external-graphic src=\"" + logoBase64 + "\" "
                                + "content-height=\"2.5cm\" content-width=\"2.2cm\" scaling=\"uniform\"/>")
                        + "</fo:block>"
                        + "</fo:table-cell>"

                        // School info cell
                        + "<fo:table-cell display-align=\"center\" text-align=\"center\">"

                        // Trust name — small
                        + "<fo:block font-size=\"10pt\" font-weight=\"bold\" color=\"#000000\">"
                        + escape(schoolProperties.getTrustName())
                        + "</fo:block>"

                        // College name — large bold
                        + "<fo:block font-size=\"16pt\" font-weight=\"bold\" color=\"#000000\" "
                        + "space-before=\"2pt\">"
                        + escape(schoolProperties.getName())
                        + "</fo:block>"

                        // Address
                        + "<fo:block font-size=\"8pt\" color=\"#333333\" space-before=\"3pt\">"
                        + "Address : " + escape(schoolProperties.getAddress())
                        + "</fo:block>"

                        // Email
                        + "<fo:block font-size=\"8pt\" color=\"#333333\" space-before=\"1pt\">"
                        + "Email : " + escape(schoolProperties.getEmail())
                        + "</fo:block>"

                        // Contact
                        + "<fo:block font-size=\"8pt\" color=\"#333333\" space-before=\"1pt\">"
                        + "Contact : " + escape(schoolProperties.getPhone())
                        + "</fo:block>"

                        // Website
                        + "<fo:block font-size=\"8pt\" color=\"#333333\" space-before=\"1pt\">"
                        + "Website : " + escape(schoolProperties.getWebsite())
                        + "</fo:block>"

                        + "</fo:table-cell>"
                        + "</fo:table-row></fo:table-body></fo:table>"
                        + "</fo:block-container>";
    }

    // ── Table Title ──
    private String buildTableTitle() {
        return
                "<fo:block font-size=\"12pt\" font-weight=\"bold\" "
                        + "text-align=\"center\" space-before=\"8pt\" space-after=\"6pt\" "
                        + "border-bottom=\"1pt solid #000000\" padding-bottom=\"4pt\">"
                        + "STUDENT LIBRARY CARD"
                        + "</fo:block>";
    }

    // ── Main Table ──
    private String buildTable(List<Student> students) {
        StringBuilder table = new StringBuilder();

        table.append("<fo:table width=\"100%\" table-layout=\"fixed\" "
                        + "border=\"1pt solid #000000\">")
                .append("<fo:table-column column-width=\"3cm\"/>")  // Card No
                .append("<fo:table-column column-width=\"2.5cm\"/>") // Issued Date
                .append("<fo:table-column column-width=\"2.5cm\"/>") // Valid Date
                .append("<fo:table-column column-width=\"2cm\"/>")  // No of Books
                .append("<fo:table-column column-width=\"3cm\"/>")  // First Name
                .append("<fo:table-column column-width=\"3cm\"/>")  // Middle Name
                .append("<fo:table-column column-width=\"3cm\"/>")  // Last Name

                // Header
                .append("<fo:table-header>")
                .append("<fo:table-row font-weight=\"bold\" background-color=\"#FFFFFF\">")
                .append(th("Card Number"))
                .append(th("Issued Date"))
                .append(th("Valid Date"))
                .append(th("No Of Books"))
                .append(th("First Name"))
                .append(th("Middle Name"))
                .append(th("Last Name"))
                .append("</fo:table-row>")
                .append("</fo:table-header>")

                .append("<fo:table-body>");

        int count = 0;
        for (Student s : students) {
            String bg = "#FFFFFF";

            // Split name into parts (First Middle Last)
            String[] nameParts = splitName(s.getName());

            table.append("<fo:table-row background-color=\"" + bg + "\">")
                    .append(tdCenter(escape(s.getLibraryCardNumber())))
                    .append(td("2018-06-01"))       // issuedDate — add field to entity
                    .append(td("2023-04-30"))       // validDate  — add field to entity
                    .append(td("2"))                // noOfBooks  — add field to entity
                    .append(tdCenter(escape(nameParts[0])))
                    .append(tdCenter(escape(nameParts[1])))
                    .append(tdCenter(escape(nameParts[2])))
                    .append("</fo:table-row>");
            count++;
        }

        table.append("</fo:table-body>")
                .append("</fo:table>");

        return table.toString();
    }

    // ── Footer ──
    private String buildFooter() {
        return
                "<fo:block border-top=\"1pt solid #CCCCCC\" "
                        + "font-size=\"7pt\" color=\"#777777\" padding-top=\"3pt\">"
                        + "<fo:table width=\"100%\" table-layout=\"fixed\">"
                        + "<fo:table-column column-width=\"10cm\"/>"
                        + "<fo:table-column column-width=\"8cm\"/>"
                        + "<fo:table-body><fo:table-row>"
                        + "<fo:table-cell>"
                        + "<fo:block text-align=\"left\">"
                        + escape(schoolProperties.getName())
                        + "</fo:block>"
                        + "</fo:table-cell>"
                        + "<fo:table-cell>"
                        + "<fo:block text-align=\"right\">"
                        + "Page <fo:page-number/> of "
                        + "<fo:page-number-citation ref-id=\"last-page\"/>"
                        + "</fo:block>"
                        + "</fo:table-cell>"
                        + "</fo:table-row></fo:table-body></fo:table>"
                        + "</fo:block>";
    }

    // ── Cell Helpers ──
    private String th(String text) {
        return "<fo:table-cell border=\"1pt solid #000000\" padding=\"3pt\">"
                + "<fo:block font-size=\"8pt\" font-weight=\"bold\" text-align=\"center\">"
                + text +
                "</fo:block>"
                + "</fo:table-cell>";
    }

    private String td(String text) {
        return "<fo:table-cell border=\"1pt solid #DDDDDD\" padding=\"3pt\">"
                + "<fo:block font-size=\"8pt\">" + text + "</fo:block>"
                + "</fo:table-cell>";
    }
    private String tdCenter(String text) {
        return "<fo:table-cell border=\"1pt solid #DDDDDD\" padding=\"3pt\">"
                + "<fo:block font-size=\"8pt\" text-align=\"center\">"
                + text
                + "</fo:block>"
                + "</fo:table-cell>";
    }

    // Split "First Middle Last" → ["First", "Middle", "Last"]
    private String[] splitName(String fullName) {
        if (fullName == null) return new String[]{"", "", ""};
        String[] parts = fullName.trim().split("\\s+");
        if (parts.length == 1) return new String[]{parts[0], "", ""};
        if (parts.length == 2) return new String[]{parts[0], "", parts[1]};
        return new String[]{parts[0], parts[1], parts[2]};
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