package com.Student_Report.Student_Report.reports.config;


import org.apache.fop.apps.FopFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.net.URI;

@Configuration
public class FopConfig {

    @Bean
    public FopFactory fopFactory() throws Exception {
        ClassPathResource resource = new ClassPathResource("fop.xconf");
        if (resource.exists()) {
            return FopFactory.newInstance(resource.getFile().toURI());
        }
        // Fallback if fop.xconf not found
        return FopFactory.newInstance(new URI("file:///"));
    }
}