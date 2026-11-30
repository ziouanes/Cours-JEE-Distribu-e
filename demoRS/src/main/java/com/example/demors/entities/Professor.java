package com.example.demors.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PROFESSORS")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PROF")
    private Integer idProf;

    @Column(name = "FIRST_NAME_PROF")
    private String firstNameProf;

    @Column(name = "LAST_NAME_PROF")
    private String lastNameProf;

    @Column(name = "EMAIL_PROF", unique = true)
    private String emailProf;

    @Column(name = "SPECIALITY_PROF")
    private String specialityProf;

    public Professor() {
    }

    public Professor(String firstNameProf, String lastNameProf, String emailProf, String specialityProf) {
        this.firstNameProf = firstNameProf;
        this.lastNameProf = lastNameProf;
        this.emailProf = emailProf;
        this.specialityProf = specialityProf;
    }

    public Integer getIdProf() { return idProf; }
    public void setIdProf(Integer idProf) { this.idProf = idProf; }

    public String getFirstNameProf() { return firstNameProf; }
    public void setFirstNameProf(String firstNameProf) { this.firstNameProf = firstNameProf; }

    public String getLastNameProf() { return lastNameProf; }
    public void setLastNameProf(String lastNameProf) { this.lastNameProf = lastNameProf; }

    public String getEmailProf() { return emailProf; }
    public void setEmailProf(String emailProf) { this.emailProf = emailProf; }

    public String getSpecialityProf() { return specialityProf; }
    public void setSpecialityProf(String specialityProf) { this.specialityProf = specialityProf; }

    @Override
    public String toString() {
        return "Professor [idProf=" + idProf + ", firstNameProf=" + firstNameProf + ", lastNameProf=" + lastNameProf
                + ", emailProf=" + emailProf + ", specialityProf=" + specialityProf + "]";
    }
}
