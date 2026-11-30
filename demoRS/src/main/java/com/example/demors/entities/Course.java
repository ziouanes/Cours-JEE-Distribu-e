package com.example.demors.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "COURSES")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_COURSE")
    private Integer idCourse;

    @Column(name = "TITLE_COURSE", nullable = false)
    private String titleCourse;

    @Column(name = "DESCRIPTION_COURSE")
    private String descriptionCourse;

    @Column(name = "HOURS_COURSE")
    private Integer hoursCourse;

    // Many courses -> one professor (foreign key ID_PROF in table COURSES)
    @ManyToOne
    @JoinColumn(name = "ID_PROF")
    private Professor professor;

    // Many courses <-> many students (join table COURSE_STUDENT)
    @ManyToMany
    @JoinTable(name = "COURSE_STUDENT",
            joinColumns = @JoinColumn(name = "ID_COURSE"),
            inverseJoinColumns = @JoinColumn(name = "ID_STUDENT"))
    private Set<Student> students = new HashSet<>();

    public Course() {
    }

    public Course(String titleCourse, String descriptionCourse, Integer hoursCourse, Professor professor) {
        this.titleCourse = titleCourse;
        this.descriptionCourse = descriptionCourse;
        this.hoursCourse = hoursCourse;
        this.professor = professor;
    }

    public Integer getIdCourse() { return idCourse; }
    public void setIdCourse(Integer idCourse) { this.idCourse = idCourse; }

    public String getTitleCourse() { return titleCourse; }
    public void setTitleCourse(String titleCourse) { this.titleCourse = titleCourse; }

    public String getDescriptionCourse() { return descriptionCourse; }
    public void setDescriptionCourse(String descriptionCourse) { this.descriptionCourse = descriptionCourse; }

    public Integer getHoursCourse() { return hoursCourse; }
    public void setHoursCourse(Integer hoursCourse) { this.hoursCourse = hoursCourse; }

    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }

    public Set<Student> getStudents() { return students; }
    public void setStudents(Set<Student> students) { this.students = students; }

    @Override
    public String toString() {
        return "Course [idCourse=" + idCourse + ", titleCourse=" + titleCourse + ", hoursCourse=" + hoursCourse + "]";
    }
}
