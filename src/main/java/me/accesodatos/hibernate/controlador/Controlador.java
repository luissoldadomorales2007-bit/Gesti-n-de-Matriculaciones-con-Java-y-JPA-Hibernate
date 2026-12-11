/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;
import me.accesodatos.hibernate.utilidades.ImportarDatosAlumnos;
import me.accesodatos.hibernate.utilidades.ImportarDatosModulos;

/**
 *
 * @author fperez Patron Singleton para el Controlador
 */
public class Controlador {

    private static final Logger LOGGER = Logger.getLogger(Controlador.class.getName());
    private static Controlador instanciaControlador = null;
    private String nombre_pu = "";

    private Controlador(String nombre_pu) {
        this.nombre_pu = nombre_pu;
    }

    public static Controlador getInstanciaControlador(String nombre_pu) {
        if (instanciaControlador == null) {
            instanciaControlador = new Controlador(nombre_pu);
        }
        return instanciaControlador;
    }

    public void borrarDatos(boolean borrarTabla, String nombreTabla) {
        String sql;
        String msg;
        EntityTransaction transaccion = null; //Para ser usado en catch

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(this.nombre_pu); EntityManager em = emf.createEntityManager()) {

            //Comprobamos si la tabla ha sido creada
            sql = String.format("SHOW TABLES LIKE '%s'", nombreTabla);
            List<?> resultado = em.createNativeQuery(sql).getResultList();
            if (!resultado.isEmpty()) {
                if (borrarTabla) {
                    sql = String.format("DROP TABLE %s", nombreTabla);
                    msg = String.format("Borrada TABLA '%s'", nombreTabla);
                } else {
                    sql = String.format("DELETE FROM %s", nombreTabla);
                    msg = String.format("ELIMINADO los registros de la tabla '%s'", nombreTabla);
                }

                //Mediante transaccion borramo los datos
                transaccion = em.getTransaction();
                transaccion.begin();
                Query q = em.createNativeQuery(sql);
                q.executeUpdate();
                transaccion.commit();
                System.out.println(msg);
            } else {
                msg = String.format("ERROR!! Tabla: %s NO CREADA", nombreTabla);
                System.out.println(msg);
            }
        } catch (Exception e) {
            if (transaccion != null && transaccion.isActive()) {
                transaccion.rollback();
            }
            e.printStackTrace();
        }

    }

    public void ingestarDatosAlumnos(String rutaFichero) {
        //Leemos el fichero de datos
        String msg;
        File fichero = new File(rutaFichero);

        if (!fichero.exists()) {
            msg = String.format("El fichero: %s NO EXISTE!", rutaFichero);
            LOGGER.warning(msg);
            System.exit(0);
        }

        msg = String.format("Lectura del fichero: %s", fichero.getAbsolutePath());
        LOGGER.info(msg);
        List<Alumno> alumnos = ImportarDatosAlumnos.leerFicheroDatos(fichero.getAbsolutePath());

        //Ingesta del fichero Alumnos en Base de Datos
        EntityTransaction transaccion = null; //Para ser usado en catch
        try (
                // IMPORTANTE: Por simplicidad, NO se implementa in patron Singleton para EntityManagerFactory
                EntityManagerFactory emf
                = Persistence.createEntityManagerFactory(this.nombre_pu); EntityManager em = emf.createEntityManager();) {

            transaccion = em.getTransaction();
            transaccion.begin();

            for (Alumno alumno : alumnos) {
                em.persist(alumno);
            }
            transaccion.commit();

        } catch (Exception e) {
            if (transaccion != null && transaccion.isActive()) {
                transaccion.rollback();
            }
            e.printStackTrace();
        }

    }

    public void ingesterDatosModulos(String rutaFichero) {
//Leemos el fichero de datos
        String msg;
        File fichero = new File(rutaFichero);

        if (!fichero.exists()) {
            msg = String.format("El fichero: %s NO EXISTE!", rutaFichero);
            LOGGER.warning(msg);
            System.exit(0);
        }

        msg = String.format("Lectura del fichero: %s", fichero.getAbsolutePath());
        LOGGER.info(msg);
        
        List<Modulo> modulos = ImportarDatosModulos.leerFicheroDatos(fichero.getAbsolutePath());

        //Ingesta del fichero Alumnos en Base de Datos
        EntityTransaction transaccion = null; //Para ser usado en catch
        try (
                // IMPORTANTE: Por simplicidad, NO se implementa in patron Singleton para EntityManagerFactory
                EntityManagerFactory emf
                = Persistence.createEntityManagerFactory(this.nombre_pu); 
                EntityManager em = emf.createEntityManager();) {

            transaccion = em.getTransaction();
            transaccion.begin();

            for (Modulo modulo : modulos) {
                em.persist(modulo);
            }
            transaccion.commit();

        } catch (Exception e) {
            if (transaccion != null && transaccion.isActive()) {
                transaccion.rollback();
            }
            e.printStackTrace();
        }
    }

}
