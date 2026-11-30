package com.example.demors.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demors.entities.Course;
import com.example.demors.repositories.CourseRepository;
import com.example.demors.repositories.StudentRepository;

@Service
public class StudentServiceImpl implements IStudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // ---------- Service 1: tuition (4000 $ per student) ----------

    @Override
    public long countStudents() {
        return studentRepository.count();
    }

    @Override
    public double calculTotalStudents() {
        return countStudents() * PRICE_PER_STUDENT;
    }

    @Override
    public double calculTotalCourse(int idCourse) {
        Course course = courseRepository.findById(idCourse)
                .orElseThrow(() -> new IllegalArgumentException("Course " + idCourse + " not found"));
        return course.getStudents().size() * PRICE_PER_STUDENT;
    }

    // ---------- Service 2: TVA 10 % ----------

    @Override
    public double calculTva(double amount) {
        return round(amount * TVA_RATE);
    }

    @Override
    public double calculTtc(double amount) {
        return round(amount + calculTva(amount));
    }

    // ---------- Both together ----------

    @Override
    public Map<String, Object> summary() {
        double totalHt = calculTotalStudents();
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("nbStudents", countStudents());
        result.put("pricePerStudent", PRICE_PER_STUDENT);
        result.put("totalHT", totalHt);
        result.put("tvaRate", "10%");
        result.put("tva", calculTva(totalHt));
        result.put("totalTTC", calculTtc(totalHt));
        return result;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
