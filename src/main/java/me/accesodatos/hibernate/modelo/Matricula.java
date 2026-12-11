/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.modelo;

import java.util.Collection;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * @author fperez
 */
@Entity
@Table(name = "matriculas", schema = "hibernate_db")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private int matriculaId;

    @OneToOne
    @JoinColumn(name = "moduloId", nullable = false)
    private Modulo moduloFP;

    @ManyToOne
    @JoinColumn(name = "idAlumno", nullable = false)
    private Alumno alumno;

    public Matricula() {
    }

    public Matricula(Modulo moduloFP, Alumno alumno) {
        this.moduloFP = moduloFP;
        this.alumno = alumno;
    }

    public int getMatriculaId() {
        return matriculaId;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public Modulo getModuloFP() {
        return moduloFP;
    }

    public void setModuloFP(Modulo moduloFP) {
        this.moduloFP = moduloFP;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

}
