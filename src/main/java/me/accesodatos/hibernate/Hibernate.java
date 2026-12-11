/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;
import me.accesodatos.hibernate.controlador.Controlador;
import me.accesodatos.hibernate.matriculacion.MatriculacionServicio;
import me.accesodatos.hibernate.matriculacion.SimulacionMatriculacion;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;

/**
 *
 * @author fperez
 */
public class Hibernate {

    private static final Logger LOGGER = Logger.getLogger(Hibernate.class.getName());
    private static final int OPCION_SALIR = 0;
    private static final Path DATOS = Paths.get("datos/");
    private static final Path DATOS_ALUMNOS = Paths.get(DATOS.toString(), "alumnos.csv");
    private static final Path DATOS_MODULOS = Paths.get(DATOS.toString(), "modulos.csv");
    private static String msg = "Opción no disponible";
    private static String NOMBRE_PU = "hibernate_pu";
    private static Controlador controlador = null;

    public static void main(String[] args) {

        //Nombre de la Persistence Unit
        // lectura de arguments
        controlador = Controlador.getInstanciaControlador(NOMBRE_PU);

        Scanner input = new Scanner(System.in);

        int opcion = 0;
        do {
            System.out.println("Elije una opción");
            System.out.println("=== Gestión de Alumnos ===");
            System.out.println("1. Ingesta los datos de Alumnos");
            System.out.println("2. Borrar datos de Alumnos");
            System.out.println("3. Borrar la tabla Alumnos");
            System.out.println("=== Gestión de Modulos ===");
            System.out.println("10. Ingesta de los datos de Modulos");
            System.out.println("13. Borrar la tabla Modulos");
            System.out.println("=== Matriculación ===");
            System.out.println("20. Simulación de Matriculación");
            System.out.println("21. Listar los alumnos matriculados");
            System.out.println("23. Borrar la tabla Matriculas");
            System.out.printf("%d. Salir\n", OPCION_SALIR);

            System.out.print("Elije una opción: ");

            while (!input.hasNextInt()) {
                System.out.println("Por favor, elije una opacion");
                input.next();
            }
            opcion = input.nextInt();

            switch (opcion) {
                case 1:
                    Path ruta = (args.length > 0) ? Paths.get(args[0]) : DATOS_ALUMNOS;
                    msg = String.format("Ingestando fichero %s", ruta.toString());
                    System.out.println(msg);
                    controlador.ingestarDatosAlumnos(ruta.toString());
                    break;
                case 2:
                    controlador.borrarDatos(false, "alumnos");
                    break;
                case 3:
                    controlador.borrarDatos(true, "alumnos");
                    break;
                case 10:
                    msg = String.format("Ingestando fichero %s", DATOS_MODULOS.toString());
                    controlador.ingesterDatosModulos(DATOS_MODULOS.toString());
                    break;
                case 13:
                    controlador.borrarDatos(true, "modulos");
                    break;
                case 20:
                    SimulacionMatriculacion.simulacionMatriculacion(NOMBRE_PU);
                    break;
                case 21:
                    new MatriculacionServicio(NOMBRE_PU).mostrarMatriculados();
                    break;
                case 23:
                    controlador.borrarDatos(true, "matriculas");
                    break;
                default:
                    System.out.println("Cerrando el programa");
            }

        } while (opcion != OPCION_SALIR);

    }
}