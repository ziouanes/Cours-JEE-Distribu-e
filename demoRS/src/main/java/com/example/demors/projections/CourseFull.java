package com.example.demors.projections;

import java.util.Set;

import org.springframework.data.rest.core.config.Projection;

import com.example.demors.entities.Course;
import com.example.demors.entities.Professor;
import com.example.demors.entities.Student;

/** Shows a course with its professor and students inline (?projection=full). */
@Projection(name = "full", types = Course.class)
public interface CourseFull {
    Integer getIdCourse();
    String getTitleCourse();
    String getDescriptionCourse();
    Integer getHoursCourse();
    Professor getProfessor();
    Set<Student> getStudents();
}
