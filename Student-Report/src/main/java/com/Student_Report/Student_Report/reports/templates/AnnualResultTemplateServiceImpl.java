package com.Student_Report.Student_Report.reports.templates;

git add .

import com.Student_Report.Student_Report.reports.config.SchoolProperties;
import com.Student_Report.Student_Report.reports.domain.AnnualResultRequestTO;
import com.Student_Report.Student_Report.reports.domain.Ranker;
import com.Student_Report.Student_Report.reports.domain.SubjectTopper;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnnualResultTemplateServiceImpl implements AnnualResultTemplateService {

    private final SchoolProperties schoolProperties;
    private final PdfUtil pdfUtil;

    @Override
    public String buildFo(AnnualResultRequestTO req) {
        String logoBase64 = pdfUtil.imageToBase64(schoolProperties.getLogo());
        StringBuilder sb = new StringBuilder();

        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">\n");

        // Layout with English-friendly font
        sb.append("<fo:layout-master-set>\n")
                .append("  <fo:simple-page-master master-name=\"A4\" page-height=\"29.7cm\" page-width=\"21cm\" margin=\"1.5cm\">\n")
                .append("    <fo:region-body font-family=\"Arial Unicode MS, Arial, sans-serif\" font-size=\"11pt\"/>\n")
                .append("  </fo:simple-page-master>\n")
                .append("</fo:layout-master-set>\n");

        sb.append("<fo:page-sequence master-reference=\"A4\">\n")
                .append("  <fo:flow flow-name=\"xsl-region-body\">\n");

        sb.append(buildHeader(logoBase64));

        // Title in English
        sb.append("<fo:block text-align=\"center\" font-size=\"16pt\" font-weight=\"bold\" space-after=\"8pt\">")
                .append("ANNUAL RESULT 2024-25")
                .append("</fo:block>\n");

        sb.append("<fo:block text-align=\"center\" font-size=\"14pt\" space-after=\"18pt\">")
                .append("Class : ").append(escape(req.getClassName()))
                .append("    Division : ").append(escape(req.getDivision()))
                .append("</fo:block>\n");

        sb.append(buildTopRankersTable(req));
        sb.append(buildSubjectToppersTable(req));
        sb.append(buildClassResultSummary(req));
        sb.append(buildSignatures());

        sb.append("  </fo:flow>\n");
        sb.append("</fo:page-sequence>\n");
        sb.append("</fo:root>");

        return sb.toString();
    }

    private String buildHeader(String logoBase64) {
        String logoBlock = "";
        if (logoBase64 != null && !logoBase64.isEmpty()) {
            logoBlock = "<fo:external-graphic src=\"" + logoBase64
                    + "\" content-height=\"1.8cm\" content-width=\"1.8cm\" scaling=\"uniform\"/>";
        }

        return "<fo:block-container border=\"1pt solid #CCCCCC\" padding=\"8pt\" space-after=\"15pt\">\n" +
                "  <fo:table width=\"100%\" table-layout=\"fixed\">\n" +
                "    <fo:table-column column-width=\"3cm\"/>\n" +
                "    <fo:table-column column-width=\"15cm\"/>\n" +
                "    <fo:table-body>\n" +
                "      <fo:table-row>\n" +
                "        <fo:table-cell text-align=\"center\">\n" +
                "          <fo:block>" + logoBlock + "</fo:block>\n" +
                "        </fo:table-cell>\n" +
                "        <fo:table-cell text-align=\"center\">\n" +
                "          <fo:block font-size=\"12pt\" font-weight=\"bold\">" + escape(schoolProperties.getTrustName()) + "</fo:block>\n" +
                "          <fo:block font-size=\"15pt\" font-weight=\"bold\">" + escape(schoolProperties.getName()) + "</fo:block>\n" +
                "          <fo:block font-size=\"9pt\">" + escape(schoolProperties.getAddress()) + "</fo:block>\n" +
                "        </fo:table-cell>\n" +
                "      </fo:table-row>\n" +
                "    </fo:table-body>\n" +
                "  </fo:table>\n" +
                "</fo:block-container>\n";
    }

    private String buildTopRankersTable(AnnualResultRequestTO req) {
        StringBuilder sb = new StringBuilder();
        sb.append("<fo:block font-size=\"13pt\" font-weight=\"bold\" space-before=\"15pt\" space-after=\"6pt\">TOP THREE RANKERS</fo:block>\n");

        sb.append("<fo:table table-layout=\"fixed\" width=\"100%\" border=\"1pt solid black\" space-after=\"15pt\">\n")
                .append("  <fo:table-column column-width=\"6%\"/>\n")
                .append("  <fo:table-column column-width=\"10%\"/>\n")
                .append("  <fo:table-column column-width=\"40%\"/>\n")
                .append("  <fo:table-column column-width=\"24%\"/>\n")
                .append("  <fo:table-column column-width=\"20%\"/>\n");

        sb.append("  <fo:table-header>\n    <fo:table-row background-color=\"#E6E6E6\">\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Sr.No.</fo:block></fo:table-cell>\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Rank</fo:block></fo:table-cell>\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Student Full Name</fo:block></fo:table-cell>\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Total Marks (Out of 250)</fo:block></fo:table-cell>\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Percentage</fo:block></fo:table-cell>\n")
                .append("    </fo:table-row>\n  </fo:table-header>\n")
                .append("  <fo:table-body>\n");

        if (req.getTopRankers() != null) {
            for (Ranker r : req.getTopRankers()) {
                sb.append("    <fo:table-row>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>").append(r.getSerialNo() != null ? r.getSerialNo() : "").append("</fo:block></fo:table-cell>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>").append(escape(r.getRank())).append("</fo:block></fo:table-cell>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>").append(escape(r.getStudentName())).append("</fo:block></fo:table-cell>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\" text-align=\"center\"><fo:block>").append(r.getTotalMarks() != null ? r.getTotalMarks() : "").append("</fo:block></fo:table-cell>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\" text-align=\"center\"><fo:block>").append(r.getPercentage() != null ? String.format("%.2f", r.getPercentage()) + "%" : "").append("</fo:block></fo:table-cell>\n")
                        .append("    </fo:table-row>\n");
            }
        }
        sb.append("  </fo:table-body>\n</fo:table>\n");
        return sb.toString();
    }

    private String buildSubjectToppersTable(AnnualResultRequestTO req) {
        StringBuilder sb = new StringBuilder();
        sb.append("<fo:block font-size=\"13pt\" font-weight=\"bold\" space-before=\"15pt\" space-after=\"6pt\">SUBJECT WISE TOPPER</fo:block>\n");

        sb.append("<fo:table table-layout=\"fixed\" width=\"100%\" border=\"1pt solid black\" space-after=\"15pt\">\n")
                .append("  <fo:table-column column-width=\"32%\"/>\n")
                .append("  <fo:table-column column-width=\"48%\"/>\n")
                .append("  <fo:table-column column-width=\"20%\"/>\n");

        sb.append("  <fo:table-header>\n    <fo:table-row background-color=\"#E6E6E6\">\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Subject</fo:block></fo:table-cell>\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Student Full Name</fo:block></fo:table-cell>\n")
                .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block font-weight=\"bold\">Marks (Out of 50)</fo:block></fo:table-cell>\n")
                .append("    </fo:table-row>\n  </fo:table-header>\n")
                .append("  <fo:table-body>\n");

        if (req.getSubjectToppers() != null) {
            for (SubjectTopper st : req.getSubjectToppers()) {
                sb.append("    <fo:table-row>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>").append(escape(st.getSubject())).append("</fo:block></fo:table-cell>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>").append(escape(st.getStudentName())).append("</fo:block></fo:table-cell>\n")
                        .append("      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\" text-align=\"center\"><fo:block>").append(st.getMarks() != null ? st.getMarks() : "").append("</fo:block></fo:table-cell>\n")
                        .append("    </fo:table-row>\n");
            }
        }
        sb.append("  </fo:table-body>\n</fo:table>\n");
        return sb.toString();
    }

    private String buildClassResultSummary(AnnualResultRequestTO req) {
        StringBuilder sb = new StringBuilder();
        sb.append("<fo:block font-size=\"13pt\" font-weight=\"bold\" space-before=\"15pt\" space-after=\"6pt\">CLASS RESULT SUMMARY</fo:block>\n");

        sb.append("<fo:table table-layout=\"fixed\" width=\"100%\" border=\"1pt solid black\" space-after=\"15pt\">\n")
                .append("  <fo:table-column column-width=\"45%\"/>\n")
                .append("  <fo:table-column column-width=\"55%\"/>\n")
                .append("  <fo:table-body>\n");

        sb.append(tableRow("Total Students", req.getTotalStudent() != null ? req.getTotalStudent().toString() : ""));
        sb.append(tableRow("Passed Students", req.getPassedStudent() != null ? req.getPassedStudent().toString() : ""));
        sb.append(tableRow("Re-Exam Students", req.getReExamStudent() != null ? req.getReExamStudent().toString() : ""));
        sb.append(tableRow("Class Percentage", req.getClassPercentage() != null ? String.format("%.2f", req.getClassPercentage()) + " %" : ""));

        sb.append("  </fo:table-body>\n</fo:table>\n");
        return sb.toString();
    }

    private String tableRow(String label, String value) {
        return "    <fo:table-row>\n" +
                "      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>" + label + "</fo:block></fo:table-cell>\n" +
                "      <fo:table-cell border=\"1pt solid black\" padding=\"6pt\"><fo:block>" + value + "</fo:block></fo:table-cell>\n" +
                "    </fo:table-row>\n";
    }

    private String buildSignatures() {
        return "<fo:block-container height=\"5cm\" space-before=\"35pt\">\n" +
                "  <fo:table width=\"100%\" table-layout=\"fixed\">\n" +
                "    <fo:table-column column-width=\"50%\"/>\n" +
                "    <fo:table-column column-width=\"50%\"/>\n" +
                "    <fo:table-body>\n" +
                "      <fo:table-row>\n" +
                "        <fo:table-cell>\n" +
                "          <fo:block text-align=\"left\" font-size=\"12pt\">Class Teacher</fo:block>\n" +
                "          <fo:block space-before=\"40pt\">___________________________</fo:block>\n" +
                "        </fo:table-cell>\n" +
                "        <fo:table-cell>\n" +
                "          <fo:block text-align=\"right\" font-size=\"12pt\">Principal / Examiner</fo:block>\n" +
                "          <fo:block space-before=\"40pt\">___________________________</fo:block>\n" +
                "        </fo:table-cell>\n" +
                "      </fo:table-row>\n" +
                "    </fo:table-body>\n" +
                "  </fo:table>\n" +
                "</fo:block-container>\n";
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }
}