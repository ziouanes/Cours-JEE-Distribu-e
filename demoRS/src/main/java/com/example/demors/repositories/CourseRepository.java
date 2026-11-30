package com.example.demors.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import com.example.demors.entities.Course;
import com.example.demors.projections.CourseFull;

/**
 *   GET/POST          /api/courses
 *   GET/PUT/PATCH/DEL /api/courses/{id}
 *   GET/PUT           /api/courses/{id}/professor   (the course's professor)
 *   GET/POST/PUT      /api/courses/{id}/students    (the course's students)
 *   GET               /api/courses/{id}?projection=full  (course with prof + students inline)
 */
@RepositoryRestResource(path = "courses", collectionResourceRel = "courses", excerptProjection = CourseFull.class)
public interface CourseRepository extends JpaRepository<Course, Integer> {

    // GET /api/courses/search/byTitle?title=java
    @RestResource(path = "byTitle", rel = "byTitle")
    List<Course> findByTitleCourseContainsIgnoreCase(@Param("title") String title);

    // GET /api/courses/search/byProfessor?id=1
    @RestResource(path = "byProfessor", rel = "byProfessor")
    List<Course> findByProfessorIdProf(@Param("id") Integer id);

    // GET /api/courses/search/byStudent?id=1
    @RestResource(path = "byStudent", rel = "byStudent")
    List<Course> findByStudentsIdStudent(@Param("id") Integer id);
}
