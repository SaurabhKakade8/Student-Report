package com.Student_Report.Student_Report.reports.util;



import lombok.RequiredArgsConstructor;
import org.apache.fop.apps.Fop;
import org.apache.fop.apps.FopFactory;
import org.apache.fop.apps.MimeConstants;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import javax.xml.transform.Transformer;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.sax.SAXTransformerFactory;
import javax.xml.transform.stream.StreamSource;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.util.Base64;

@Component
@RequiredArgsConstructor
public class PdfUtil {

    private final FopFactory fopFactory;
    private final ResourceLoader resourceLoader;

    public String imageToBase64(String resourcePath) {
        if (resourcePath == null || resourcePath.isEmpty()) {
            return "";
        }
        try {
            Resource resource = resourceLoader.getResource(resourcePath);
            if (!resource.exists()) {
                System.out.println("Logo not found at: " + resourcePath);
                return "";
            }
            try (InputStream is = resource.getInputStream()) {
                byte[] bytes = is.readAllBytes();
                // Detect image type from path
                String mediaType = "image/png";
                if (resourcePath.toLowerCase().endsWith(".jpg")
                        || resourcePath.toLowerCase().endsWith(".jpeg")) {
                    mediaType = "image/jpeg";
                }
                return "data:" + mediaType + ";base64,"
                        + Base64.getEncoder().encodeToString(bytes);
            }
        } catch (IOException e) {
            System.out.println("Error loading logo: " + e.getMessage());
            return "";
        }
    }

    public void buildPdf(String foContent, OutputStream outputStream) throws Exception {

        SAXTransformerFactory saxFactory = (SAXTransformerFactory)
                SAXTransformerFactory.newInstance(
                        "com.sun.org.apache.xalan.internal.xsltc.trax.TransformerFactoryImpl",
                        null
                );

        Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, outputStream);
        Transformer transformer = saxFactory.newTransformer();
        transformer.transform(
                new StreamSource(new StringReader(foContent)),
                new SAXResult(fop.getDefaultHandler())
        );
    }
}

