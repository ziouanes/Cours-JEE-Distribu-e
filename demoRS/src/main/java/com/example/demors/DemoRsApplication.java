package com.example.demors;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demors.entities.Course;
import com.example.demors.entities.Professor;
import com.example.demors.entities.Student;
import com.example.demors.repositories.CourseRepository;
import com.example.demors.repositories.ProfessorRepository;
import com.example.demors.repositories.StudentRepository;

@SpringBootApplication
public class DemoRsApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoRsApplication.class, args);
    }

    // Inserts sample data on first start (replaces TestDao)
    @Bean
    CommandLineRunner init(StudentRepository studentRepo, ProfessorRepository profRepo, CourseRepository courseRepo) {
        return args -> {
            if (studentRepo.count() == 0) {
                studentRepo.save(new Student("Mehdi", "Mehdi", LocalDate.of(2004, 12, 23)));
                studentRepo.save(new Student("FZ", "Tima", LocalDate.of(2004, 12, 23)));
                studentRepo.save(new Student("aaa", "bbbb", LocalDate.of(2003, 5, 10)));
            }

            if (profRepo.count() == 0) {
                Professor p1 = profRepo.save(new Professor("Said", "Chougdali", "s.chougdali@isga.ma", "JEE"));
                Professor p2 = profRepo.save(new Professor("Nadia", "Amrani", "n.amrani@isga.ma", "Databases"));

                List<Student> students = studentRepo.findAll();

                Course c1 = new Course("JEE Distribue", "SOAP, REST, Spring Boot", 40, p1);
                Course c2 = new Course("Spring Data REST", "Repositories exposed as REST APIs", 20, p1);
                Course c3 = new Course("MySQL", "SQL and database design", 30, p2);

                c1.getStudents().addAll(students);
                if (!students.isEmpty()) {
                    c2.getStudents().add(students.get(0));
                    c3.getStudents().add(students.get(students.size() - 1));
                }
                courseRepo.saveAll(List.of(c1, c2, c3));
            }

            studentRepo.findAll().forEach(System.out::println);
            profRepo.findAll().forEach(System.out::println);
            courseRepo.findAll().forEach(System.out::println);
        };
    }
}
