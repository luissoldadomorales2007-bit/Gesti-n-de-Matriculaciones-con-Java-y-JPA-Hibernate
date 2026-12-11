/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.utilidades;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.accesodatos.hibernate.modelo.Modulo;

/**
 *
 * @author fperez
 */
public class ImportarDatosModulos {
    
        
    public static List<Modulo> leerFicheroDatos(String rutaFichero) {
        return leerFicheroDatosModulos(rutaFichero, true);
    }

    public static List<Modulo> leerFicheroDatosModulos(String rutaFichero,
            boolean primerLineaCabecera) {

        {
            List<Modulo> modulos = new ArrayList<Modulo>();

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
                        String nombreModulo = datos[0].trim();
                        int horasModulo = Integer.parseInt(datos[1].trim());
                        String codModulo = datos[2].trim();
                        modulos.add(new Modulo(nombreModulo, horasModulo,
                                codModulo));
                    }

                }

            } catch (IOException e) {
                e.printStackTrace();
            }
            return modulos;
        }
    }
}
