package com.example.demors.web;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demors.entities.Student;
import com.example.demors.repositories.StudentRepository;

/**
 * Same endpoints as the old JAX-RS class StudentRest (@Path("/std")),
 * rewritten with Spring MVC, for comparison with the Spring Data REST API.
 */
@RestController
@RequestMapping("/std")
public class StudentRestController {

    private final StudentRepository repo;

    public StudentRestController(StudentRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String index() {
        return "Hello!!!";
    }

    @GetMapping("/all")
    public List<Student> allStudent() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }

    @PostMapping("/add")
    public List<Student> addStudent(@RequestBody Student st) {
        repo.save(st);
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public List<Student> deleteStudent(@PathVariable int id) {
        repo.deleteById(id);
        return repo.findAll();
    }

    @PatchMapping("/{id}")
    public List<Student> updateStudent(@PathVariable int id, @RequestBody Student st) {
        repo.findById(id).ifPresent(s -> {
            if (st.getFirstNameStudent() != null) s.setFirstNameStudent(st.getFirstNameStudent());
            if (st.getLastNameStudent() != null) s.setLastNameStudent(st.getLastNameStudent());
            if (st.getDateBirthStudent() != null) s.setDateBirthStudent(st.getDateBirthStudent());
            repo.save(s);
        });
        return repo.findAll();
    }
}
