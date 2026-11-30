package com.example.demors.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "STUDENTS")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_STUDENT")
    private Integer idStudent;

    @Column(name = "FIRST_NAME_STUDENT")
    private String firstNameStudent;

    @Column(name = "LAST_NAME_STUDENT")
    private String lastNameStudent;

    @Column(name = "DATE_BIRTH_STUDENT")
    private LocalDate dateBirthStudent;

    public Student() {
    }

    public Student(String firstNameStudent, String lastNameStudent, LocalDate dateBirthStudent) {
        this.firstNameStudent = firstNameStudent;
        this.lastNameStudent = lastNameStudent;
        this.dateBirthStudent = dateBirthStudent;
    }

    public Integer getIdStudent() { return idStudent; }
    public void setIdStudent(Integer idStudent) { this.idStudent = idStudent; }

    public String getFirstNameStudent() { return firstNameStudent; }
    public void setFirstNameStudent(String firstNameStudent) { this.firstNameStudent = firstNameStudent; }

    public String getLastNameStudent() { return lastNameStudent; }
    public void setLastNameStudent(String lastNameStudent) { this.lastNameStudent = lastNameStudent; }

    public LocalDate getDateBirthStudent() { return dateBirthStudent; }
    public void setDateBirthStudent(LocalDate dateBirthStudent) { this.dateBirthStudent = dateBirthStudent; }

    @Override
    public String toString() {
        return "Student [idStudent=" + idStudent + ", firstNameStudent=" + firstNameStudent
                + ", lastNameStudent=" + lastNameStudent + ", dateBirthStudent=" + dateBirthStudent + "]";
    }
}
