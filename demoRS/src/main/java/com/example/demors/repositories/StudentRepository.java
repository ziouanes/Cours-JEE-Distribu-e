package com.example.demors.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import com.example.demors.entities.Student;

/**
 * Spring Data REST generates the whole CRUD API from this interface
 * (it replaces IDao + DaoImpl + StudentRest):
 *   GET    /api/students          -> all students (paged)
 *   GET    /api/students/{id}     -> one student
 *   POST   /api/students          -> add
 *   PUT    /api/students/{id}     -> full update
 *   PATCH  /api/students/{id}     -> partial update
 *   DELETE /api/students/{id}     -> delete
 *   GET    /api/students/search   -> list of the query methods below
 */
@RepositoryRestResource(path = "students", collectionResourceRel = "students")
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // GET /api/students/search/byFirstName?name=Meh
    @RestResource(path = "byFirstName", rel = "byFirstName")
    List<Student> findByFirstNameStudentContainsIgnoreCase(@Param("name") String name);

    // GET /api/students/search/findByLastNameStudent?lastName=Tima
    List<Student> findByLastNameStudent(@Param("lastName") String lastName);
}
