package com.Student_Report.Student_Report.reports.templates;


import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.config.SchoolProperties;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BonafideTemplateServiceImpl implements BonafideTemplateService {

    private final SchoolProperties schoolProperties;
    private final PdfUtil pdfUtil;

    @Override
    public String buildFo(Student student) {

        String logoBase64 = pdfUtil.imageToBase64(schoolProperties.getLogo());

        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                + "<fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">"

                + "<fo:layout-master-set>"
                + "<fo:simple-page-master master-name=\"A4\" "
                + "page-height=\"29.7cm\" page-width=\"21cm\" margin=\"2cm\">"
                + "<fo:region-body/>"
                + "</fo:simple-page-master>"
                + "</fo:layout-master-set>"

                + "<fo:page-sequence master-reference=\"A4\">"
                + "<fo:flow flow-name=\"xsl-region-body\">"

                + buildHeader(logoBase64)

                + "<fo:block text-align=\"center\" font-size=\"18pt\" font-weight=\"bold\" space-before=\"20pt\">"
                + "BONAFIDE CERTIFICATE"
                + "</fo:block>"

                + "<fo:block space-before=\"20pt\" font-size=\"12pt\" text-align=\"justify\">"
                + "This is to certify that "
                + escape(student.getName())
                + " (Roll No: "
                + escape(student.getRollNumber())
                + ") is a student of Standard "
                + escape(String.valueOf(student.getYear()))
                + " of our college."
                + "</fo:block>"

                + "<fo:block space-before=\"40pt\" text-align=\"right\">"
                + "<fo:block>Principal</fo:block>"
                + "<fo:block space-before=\"30pt\">______________________</fo:block>"
                + "<fo:block font-size=\"10pt\">Signature</fo:block>"
                + "</fo:block>"

                + "</fo:flow>"
                + "</fo:page-sequence>"
                + "</fo:root>";
    }

    private String buildHeader(String logoBase64) {

        String logoBlock = "";

        if (logoBase64 != null && !logoBase64.isEmpty()) {
            logoBlock =
                    "<fo:external-graphic src=\"" + logoBase64 + "\" "
                            + "content-height=\"2.5cm\" content-width=\"2.2cm\"/>";
        }

        return "<fo:block-container border=\"1pt solid #CCCCCC\" padding=\"8pt\">"
                + "<fo:table width=\"100%\" table-layout=\"fixed\">"
                + "<fo:table-column column-width=\"3cm\"/>"
                + "<fo:table-column column-width=\"15cm\"/>"
                + "<fo:table-body>"
                + "<fo:table-row>"

                + "<fo:table-cell>"
                + "<fo:block text-align=\"center\">"
                + logoBlock
                + "</fo:block>"
                + "</fo:table-cell>"

                + "<fo:table-cell text-align=\"center\">"

                + "<fo:block font-size=\"12pt\" font-weight=\"bold\">"
                + escape(schoolProperties.getTrustName())
                + "</fo:block>"

                + "<fo:block font-size=\"16pt\" font-weight=\"bold\">"
                + escape(schoolProperties.getName())
                + "</fo:block>"

                + "<fo:block font-size=\"8pt\">"
                + escape(schoolProperties.getAddress())
                + "</fo:block>"

                + "</fo:table-cell>"

                + "</fo:table-row>"
                + "</fo:table-body>"
                + "</fo:table>"

                + "</fo:block-container>";
    }
    // ================= XML ESCAPE =================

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