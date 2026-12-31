package com.project.jobportal.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;

import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    private static final String UPLOAD_DIR = "photos";

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry resourceHandlerRegistry){
        exposeDirectory(UPLOAD_DIR, resourceHandlerRegistry);
    }

    private void exposeDirectory(String uploadDir, ResourceHandlerRegistry resourceHandlerRegistry) {
        Path path = Paths.get(uploadDir);
        resourceHandlerRegistry.addResourceHandler("/" + uploadDir +"/**").addResourceLocations("file:" + path.toAbsolutePath() + "/");
    }
}
