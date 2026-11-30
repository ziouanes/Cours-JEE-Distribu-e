package com.example.demors.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import com.example.demors.entities.Course;
import com.example.demors.entities.Professor;
import com.example.demors.entities.Student;
import com.example.demors.projections.CourseFull;

@Configuration
public class RestConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        // By default Spring Data REST hides the id in the JSON: show it
        config.exposeIdsFor(Student.class, Professor.class, Course.class);
        config.getProjectionConfiguration().addProjection(CourseFull.class);
        cors.addMapping("/**").allowedOrigins("*").allowedMethods("*");
    }
}
