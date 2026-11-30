package com.example.demors.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.demors.entities.Professor;

/**
 *   GET/POST          /api/professors
 *   GET/PUT/PATCH/DEL /api/professors/{id}
 *   GET               /api/professors/search/findBySpecialityProf?speciality=Java
 */
@RepositoryRestResource(path = "professors", collectionResourceRel = "professors")
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {

    List<Professor> findBySpecialityProf(@Param("speciality") String speciality);
}
