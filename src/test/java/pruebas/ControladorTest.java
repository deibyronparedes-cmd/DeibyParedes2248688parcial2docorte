package pruebas;

import Controlador.Controlador;
import Modelo.Estudiante;
import Modelo.Profesor;

import org.junit.Test;
import static org.junit.Assert.*;

public class ControladorTest {

    @Test
    public void testIntegracionSistema() {
        Controlador c = new Controlador();

        // Agregar datos
        Estudiante e = new Estudiante("Ana", "", "", "", "E02", "Industrial");
        Profesor p = new Profesor("Luis", "", "", "", "123", "Fisica", 10000, 10);

        c.agregarEstudiante(e);
        c.agregarProfesor(p);

        // Obtener resultados
        String estudiantes = c.mostrarEstudiantes();
        String profesores = c.mostrarProfesores();

        // Validaciones
        assertTrue(estudiantes.contains("Ana"));
        assertTrue(profesores.contains("Luis"));
    }
}