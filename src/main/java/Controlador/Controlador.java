package Controlador;

import Modelo.Estudiante;
import Modelo.Profesor;
import java.util.ArrayList;
import java.util.Collections;

public class Controlador {

    private final ArrayList<Estudiante> listaEstudiantes;
    private final ArrayList<Profesor> listaProfesores;

    // Constructor
    public Controlador() {
        listaEstudiantes = new ArrayList<>();
        listaProfesores = new ArrayList<>();
    }

    // Agregar estudiante
    public void agregarEstudiante(Estudiante e) {
        listaEstudiantes.add(e);
    }

    // Agregar profesor
    public void agregarProfesor(Profesor p) {
        listaProfesores.add(p);
    }

    // Mostrar estudiantes
    public String mostrarEstudiantes() {
        String resultado = "";
        for (Estudiante e : listaEstudiantes) {
            resultado += e.toString() + "\n";
        }
        return resultado;
    }

    // Ordenar profesores por salario (mayor a menor)
    public void ordenarProfesoresPorSalario() {
        Collections.sort(listaProfesores, (a, b) ->
                Double.compare(b.calcularSalario(), a.calcularSalario()));
    }

    // Mostrar profesores
    public String mostrarProfesores() {
        ordenarProfesoresPorSalario();
        String resultado = "";
        for (Profesor p : listaProfesores) {
            resultado += p.toString() + "\n";
        }
        return resultado;
    }

    // Total prestaciones
    public double totalPrestaciones() {
        double total = 0;
        for (Profesor p : listaProfesores) {
            total += p.calcularPrestaciones();
        }
        return total;
    }
}