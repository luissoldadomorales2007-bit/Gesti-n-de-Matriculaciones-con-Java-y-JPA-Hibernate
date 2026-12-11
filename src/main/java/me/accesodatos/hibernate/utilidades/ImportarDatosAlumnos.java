/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.utilidades;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import me.accesodatos.hibernate.modelo.Alumno;

/**
 *
 * @author fperez
 */
public class ImportarDatosAlumnos {

    
    public static List<Alumno> leerFicheroDatos(String rutaFichero) {
        return leerFicheroDatosAlumnos(rutaFichero, true);
    }

    public static List<Alumno> leerFicheroDatosAlumnos(String rutaFichero,
            boolean primerLineaCabecera) {
        List<Alumno> alumnos = new ArrayList<Alumno>();

        try (
                BufferedReader br = new BufferedReader(new FileReader(rutaFichero))) {

            String linea;
            boolean esCabecera = primerLineaCabecera;

            while ((linea = br.readLine()) != null) {
                //Saltamos la primera linea
                if (esCabecera) {
                    esCabecera = false;
                    continue;
                }

                //Saltamos lineas vacias
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String datos[] = linea.split(",");

                //Comprobamos longitud registro es igual num param constructor
                if (datos.length == 3) {
                    String nombre = datos[0].trim();
                    String appelidos = datos[1].trim();
                    String correoElectronico = datos[2].trim();
                    alumnos.add(new Alumno(nombre, appelidos,
                            correoElectronico));
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return alumnos;
    }
}
