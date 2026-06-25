package com.Student_Report.Student_Report.reports.templates;


import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.config.SchoolProperties;
import com.Student_Report.Student_Report.reports.util.PdfUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IdCardTemplateServiceImpl implements IdCardTemplateService {

    private final SchoolProperties schoolProperties;
    private final PdfUtil pdfUtil;

    @Override
    public String buildFo(Student student) {

        String logo = pdfUtil.imageToBase64(
                schoolProperties.getLogo()
        );

        String logoBlock = "";

        if (logo != null && !logo.isEmpty()) {
            logoBlock =
                    "<fo:block text-align='center'>"
                            + "<fo:external-graphic src='"
                            + logo
                            + "' content-width='2cm' content-height='2cm'/>"
                            + "</fo:block>";
        }

        return """
        <?xml version="1.0" encoding="UTF-8"?>
        <fo:root xmlns:fo="http://www.w3.org/1999/XSL/Format">

            <fo:layout-master-set>
                <fo:simple-page-master
                    master-name="A4"
                    page-height="29.7cm"
                    page-width="21cm"
                    margin="1cm">

                    <fo:region-body/>
                </fo:simple-page-master>
            </fo:layout-master-set>

            <fo:page-sequence master-reference="A4">
                <fo:flow flow-name="xsl-region-body">

                    <fo:block
                        border="2pt solid black"
                        width="8cm"
                        padding="10pt">

                        %s

                        <fo:block
                            text-align="center"
                            font-size="12pt"
                            font-weight="bold"
                            space-after="10pt">
                            %s
                        </fo:block>

                        <!-- WATERMARK -->
                        <fo:block
                            text-align="center"
                            color="#EEEEEE"
                            font-size="40pt"
                            font-weight="bold"
                            space-after="-25pt">
                            ID CARD
                        </fo:block>

                        <fo:block
                            text-align="center"
                            font-size="14pt"
                            font-weight="bold"
                            space-after="15pt">
                            STUDENT ID CARD
                        </fo:block>

                        <fo:block>
                            <fo:inline font-weight="bold">
                                Name :
                            </fo:inline>
                            %s
                        </fo:block>

                        <fo:block>
                            <fo:inline font-weight="bold">
                                Roll No :
                            </fo:inline>
                            %s
                        </fo:block>

                        <fo:block>
                            <fo:inline font-weight="bold">
                                Department :
                            </fo:inline>
                            %s
                        </fo:block>

                        <fo:block>
                            <fo:inline font-weight="bold">
                                Course :
                            </fo:inline>
                            %s
                        </fo:block>

                        <fo:block>
                            <fo:inline font-weight="bold">
                                Year :
                            </fo:inline>
                            %s
                        </fo:block>

                        <fo:block>
                            <fo:inline font-weight="bold">
                                Blood Group :
                            </fo:inline>
                            %s
                        </fo:block>

                        <fo:block
                            space-before="25pt"
                            text-align="right"
                            font-weight="bold">
                            Principal
                        </fo:block>

                    </fo:block>

                </fo:flow>
            </fo:page-sequence>

        </fo:root>
        """.formatted(
                logoBlock,
                escape(schoolProperties.getName()),
                escape(student.getName()),
                escape(student.getRollNumber()),
                escape(student.getDepartment()),
                escape(student.getCourse()),
                String.valueOf(student.getYear()),
                escape(student.getBloodGroup())
        );
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }

        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}