package me.accesodatos.hibernate.matriculacion;

import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;

/**
 * Simulacion de matriculacion. Genera, como maximo, MAX_MATRICULAS registros en
 * la tabla matriculas (contando los que ya existan).
 *
 * @author fperez
 */
public class SimulacionMatriculacion {

    /** Numero maximo de registros permitidos en la tabla matriculas. */
    private static final int MAX_MATRICULAS = 5;

    /**
     * Plan de matriculacion: cada fila es {correo del alumno, codigo del
     * modulo}. Cada modulo aparece una sola vez porque la relacion
     * Matricula -> Modulo es @OneToOne.
     */
    private static final String[][] PLAN_MATRICULACION = {
            {"carlos.mendoza@example.com", "0486"}, // Acceso a datos
            {"carlos.mendoza@example.com", "0488"}, // Desarrollo de interfaces
            {"ana.garcia@example.com", "0484"}, // Bases de datos
            {"javier.martinez@example.com", "0483"}, // Sistemas informaticos
            {"marta.sanchez@example.com", "0485"} // Programacion
    };

    public static void simulacionMatriculacion(String nombre_pu) {

        MatriculacionServicio ms = new MatriculacionServicio(nombre_pu);

        long existentes = ms.contarMatriculas();
        if (existentes < 0) {
            System.out.println("No se pudo consultar la tabla matriculas. Simulacion cancelada.");
            return;
        }

        System.out.printf("%n --- Simulación de matriculación (máximo %d registros) ---%n", MAX_MATRICULAS);
        System.out.printf("Matrículas existentes: %d%n%n", existentes);

        int creadas = 0;
        for (String[] fila : PLAN_MATRICULACION) {
            if (existentes + creadas >= MAX_MATRICULAS) {
                System.out.printf("Límite de %d matrículas alcanzado. Simulación detenida.%n", MAX_MATRICULAS);
                break;
            }

            String correo = fila[0];
            String codModulo = fila[1];

            Alumno alumno = ms.buscarAlumnoPorCorreo(correo);
            if (alumno == null) {
                System.out.printf("[OMITIDA] Alumno no encontrado: %s (¿ingestado alumnos.csv?)%n", correo);
                continue;
            }

            Modulo modulo = ms.buscarModuloPorCodigo(codModulo);
            if (modulo == null) {
                System.out.printf("[OMITIDA] Módulo no encontrado: %s (¿ingestado modulos.csv?)%n", codModulo);
                continue;
            }

            if (ms.moduloYaMatriculado(modulo)) {
                System.out.printf("[OMITIDA] El módulo %s ya tiene una matrícula%n", codModulo);
                continue;
            }

            if (ms.matriculacion(modulo, alumno)) {
                creadas++;
                System.out.printf("[CREADA]  %s -> %s%n", alumno, modulo);
            }
        }

        System.out.printf("%nMatrículas creadas en esta ejecución: %d%n", creadas);
        System.out.printf("Total de matrículas en la tabla: %d%n", ms.contarMatriculas());

        ms.mostrarMatriculados();
    }

}