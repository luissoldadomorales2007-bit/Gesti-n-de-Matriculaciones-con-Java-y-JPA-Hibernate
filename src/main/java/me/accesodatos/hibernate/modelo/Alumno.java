/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.modelo;

/**
 *
 * @author fperez
 */
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "alumnos", schema = "hibernate_db")
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private int idAlumno;

    @Basic
    @Column(nullable = false, length = 25)
    private String nombre;

    @Basic
    @Column(nullable = false, length = 50)
    private String apellidos;

    @Basic
    @Column(nullable = false, unique = true, length = 50)
    private String correoElectronicoAlumno;

    @OneToMany(mappedBy = "alumno")
    private Collection<Matricula> matriculas = new ArrayList<>();

    public Alumno() {
    }

    public Alumno(String nombre, String apellidos, String correoElectronicoAlumno) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correoElectronicoAlumno = correoElectronicoAlumno;
    }

    public int getId() {
        return idAlumno;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreoElectronico() {
        return correoElectronicoAlumno;
    }

    public void setId(int id) {
        this.idAlumno = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronicoAlumno = correoElectronico;
    }

    @Override
    public String toString() {
        String result;

        result = String.format("Alumno: %s %s - Correo Electónico: %s", this.nombre, this.apellidos, this.correoElectronicoAlumno);

        return result;
    }
}
