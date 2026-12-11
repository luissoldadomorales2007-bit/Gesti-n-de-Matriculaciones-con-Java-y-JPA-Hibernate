package me.accesodatos.hibernate.matriculacion;

import jakarta.persistence.*;
import java.util.List;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Matricula;
import me.accesodatos.hibernate.modelo.Modulo;

/**
 *
 * @author fperez
 */
public class MatriculacionServicio {

    private static final System.Logger LOG = System.getLogger(MatriculacionServicio.class.getName());

    private String nombrePU;

    public void setNombrePU(String nombrePU) {
        this.nombrePU = nombrePU;
    }

    public String getNombrePU() {
        return this.nombrePU;
    }

    public MatriculacionServicio(String nombrePU) {
        this.nombrePU = nombrePU;
    }

    public Alumno buscarAlumnoPorCorreo(String correoElectronicoAlumno) {

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU); EntityManager em = emf.createEntityManager();) {

            TypedQuery<Alumno> query = em.createQuery(
                    "SELECT a FROM Alumno a WHERE a.correoElectronicoAlumno = :correoElectronicoAlumno",
                    Alumno.class
            );
            query.setParameter("correoElectronicoAlumno", correoElectronicoAlumno);

            List<Alumno> resultado = query.getResultList();

            return resultado.isEmpty() ? null : resultado.get(0);

        } catch (Exception e) {
            System.err.printf("Error durante el proceso de busqueda del alumno con correo: %s\n", correoElectronicoAlumno);
            e.printStackTrace();
            return null;
        }

    }

    public Modulo buscarModuloPorCodigo(String codModulo) {

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU); EntityManager em = emf.createEntityManager();) {

            TypedQuery<Modulo> query = em.createQuery(
                    "SELECT a FROM Modulo a WHERE a.codModulo = :codModulo", Modulo.class);
            query.setParameter("codModulo", codModulo);

            List<Modulo> resultado = query.getResultList();

            return resultado.isEmpty() ? null : resultado.get(0);

        } catch (Exception e) {
            System.err.printf("Error durante el proceso de busqueda del alumno con correo: %s\n", codModulo);
            e.printStackTrace();
            return null;
        }

    }

    public boolean matriculacion(Modulo moduloFP, Alumno alumno) {

        EntityTransaction tx = null;

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(this.nombrePU); EntityManager em = emf.createEntityManager();) {
            tx = em.getTransaction();
            tx.begin();

            Matricula nuevaMatricula = new Matricula(moduloFP, alumno);
            em.persist(nuevaMatricula);
            tx.commit();
            return true;
        } catch (Exception e) {
            // Rollback en caso de error mientras la transacción siga activa
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error durante el proceso de ingesta de la matrícula:");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Cuenta cuantos registros hay actualmente en la tabla matriculas.
     */
    public long contarMatriculas() {

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU); EntityManager em = emf.createEntityManager();) {

            return em.createQuery("SELECT COUNT(m) FROM Matricula m", Long.class)
                    .getSingleResult();

        } catch (Exception e) {
            System.err.println("Error durante el recuento de matriculas:");
            e.printStackTrace();
            return -1;
        }
    }

    /**
     * Indica si el modulo ya tiene una matricula. La relacion Matricula ->
     * Modulo es @OneToOne, por lo que cada modulo admite una unica matricula.
     */
    public boolean moduloYaMatriculado(Modulo modulo) {

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU); EntityManager em = emf.createEntityManager();) {

            Long total = em.createQuery(
                            "SELECT COUNT(m) FROM Matricula m WHERE m.moduloFP.moduloId = :id", Long.class)
                    .setParameter("id", modulo.getId())
                    .getSingleResult();
            return total > 0;

        } catch (Exception e) {
            System.err.println("Error durante la comprobacion de matricula del modulo:");
            e.printStackTrace();
            return true; // ante la duda, no se matricula
        }
    }

    /**
     * Consulta mediante JPA/Hibernate (JPQL) todas las matriculas existentes,
     * cargando junto a cada una su alumno y su modulo, ordenadas por
     * apellidos, nombre y codigo de modulo.
     */
    public List<Matricula> listarMatriculados() {

        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU); EntityManager em = emf.createEntityManager();) {

            TypedQuery<Matricula> query = em.createQuery(
                    "SELECT m FROM Matricula m "
                            + "JOIN FETCH m.alumno a "
                            + "JOIN FETCH m.moduloFP mo "
                            + "ORDER BY a.apellidos, a.nombre, mo.codModulo",
                    Matricula.class
            );

            return query.getResultList();

        } catch (Exception e) {
            System.err.println("Error durante la consulta de alumnos matriculados:");
            e.printStackTrace();
            return new java.util.ArrayList<>();
        }
    }

    /**
     * Muestra por consola, en formato tabla, los alumnos matriculados.
     */
    public void mostrarMatriculados() {
        List<Matricula> matriculas = listarMatriculados();

        String formato = "| %-4s | %-30s | %-32s | %-8s | %-45s |%n";
        String separador = "+" + "-".repeat(6) + "+" + "-".repeat(32) + "+" + "-".repeat(34)
                + "+" + "-".repeat(10) + "+" + "-".repeat(47) + "+";

        System.out.println("\n=== Alumnos matriculados ===");
        if (matriculas.isEmpty()) {
            System.out.println("No hay alumnos matriculados.");
            return;
        }

        System.out.println(separador);
        System.out.printf(formato, "ID", "Alumno", "Correo electrónico", "Módulo", "Nombre del módulo");
        System.out.println(separador);
        for (Matricula m : matriculas) {
            Alumno a = m.getAlumno();
            Modulo mo = m.getModuloFP();
            System.out.printf(formato,
                    m.getMatriculaId(),
                    recortar(a.getApellidos() + ", " + a.getNombre(), 30),
                    recortar(a.getCorreoElectronico(), 32),
                    mo.getCodModulo(),
                    recortar(mo.getNombreModulo(), 45));
        }
        System.out.println(separador);
        System.out.printf("Total de matrículas: %d%n%n", matriculas.size());
    }

    private static String recortar(String texto, int max) {
        if (texto == null) {
            return "";
        }
        return texto.length() <= max ? texto : texto.substring(0, max - 3) + "...";
    }

}