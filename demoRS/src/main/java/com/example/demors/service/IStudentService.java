package com.example.demors.service;

import java.util.Map;

public interface IStudentService {

    double PRICE_PER_STUDENT = 4000.0; // $ per student
    double TVA_RATE = 0.10;            // 10 %

    // Tuition = number of students * 4000 $
    long countStudents();
    double calculTotalStudents();
    double calculTotalCourse(int idCourse);

    // TVA 10 %
    double calculTva(double amount);
    double calculTtc(double amount);

    // Full summary: students, total HT, TVA, total TTC
    Map<String, Object> summary();
}
