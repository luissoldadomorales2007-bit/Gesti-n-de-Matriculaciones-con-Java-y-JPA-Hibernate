/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author fperez
 */
@Entity
@Table(name="modulos", schema="hibernate_db")
public class Modulo {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(nullable=false)
    private int moduloId;
    
    @Basic
    @Column(nullable=false, length=200)
    private String nombreModulo;
    
    @Basic
    @Column(nullable=false)
    private int horasModulo;
    
    @Basic
    @Column(nullable=false, length=10)
    private String codModulo;
    

    public Modulo() {
    }

    
    
    
    public Modulo(String nombreModulo, int horasModulo, String codModulo) {
        this.nombreModulo = nombreModulo;
        this.horasModulo = horasModulo;
        this.codModulo = codModulo;
    }

    public int getId() {
        return moduloId;
    }

    public String getNombreModulo() {
        return nombreModulo;
    }

    public int getHorasModulo() {
        return horasModulo;
    }

    public String getCodModulo() {
        return codModulo;
    }
    


    public void setId(int id) {
        this.moduloId = id;
    }

    public void setNombreModulo(String nombreModulo) {
        this.nombreModulo = nombreModulo;
    }

    public void setHorasModulo(int horasModulo) {
        this.horasModulo = horasModulo;
    }

    public void setCodModulo(String codModulo) {
        this.codModulo = codModulo;
    }


    
    
    @Override
    public String toString(){
        String result;
        result = String.format("%s - %s, Duracion: %d", this.codModulo, this.nombreModulo, this.horasModulo);
        return result;
    }
}
