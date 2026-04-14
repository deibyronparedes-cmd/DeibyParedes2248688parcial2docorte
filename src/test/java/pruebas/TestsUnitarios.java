package pruebas;

import Modelo.Profesor;
import Modelo.Estudiante;
import org.junit.Test;
import static org.junit.Assert.*;
//
public class TestsUnitarios {

    @Test
    public void testCalcularSalario() {
        Profesor p = new Profesor("Carlos", "", "", "", "123", "Math", 20000, 80);
        assertEquals(2080000, p.calcularSalario(), 0.1);
    }

    @Test
    public void testCalcularPrestaciones() {
        Profesor p = new Profesor("Carlos", "", "", "", "123", "Math", 20000, 80);
        assertEquals(395200, p.calcularPrestaciones(), 0.1);
    }

    @Test
    public void testEstudianteDatos() {
        Estudiante e = new Estudiante("Juan", "", "", "", "E01", "Sistemas");
        assertEquals("Juan", e.getNombre());
        assertEquals("E01", e.getCodigo());
    }
}