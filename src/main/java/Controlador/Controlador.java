package Controlador;

import Modelo.Estudiante;
import Modelo.Profesor;
import java.util.ArrayList;
import java.util.Collections;

public class Controlador {

    private final ArrayList<Estudiante> listaEstudiantes;
    private final ArrayList<Profesor> listaProfesores;

    
    public Controlador() {
        listaEstudiantes = new ArrayList<>();
        listaProfesores = new ArrayList<>();
    }

    
    public void agregarEstudiante(Estudiante e) {
        listaEstudiantes.add(e);
    }

   
    public void agregarProfesor(Profesor p) {
        listaProfesores.add(p);
    }

    
    public String mostrarEstudiantes() {
        String resultado = "";
        for (Estudiante e : listaEstudiantes) {
            resultado += e.toString() + "\n";
        }
        return resultado;
    }

   //
    public void ordenarProfesoresPorSalario() {
        Collections.sort(listaProfesores, (a, b) ->
                Double.compare(b.calcularSalario(), a.calcularSalario()));
    }

    //
    public String mostrarProfesores() {
        ordenarProfesoresPorSalario();
        String resultado = "";
        for (Profesor p : listaProfesores) {
            resultado += p.toString() + "\n";
        }
        return resultado;
    }

    
    public double totalPrestaciones() {
        double total = 0;
        for (Profesor p : listaProfesores) {
            total += p.calcularPrestaciones();
        }
        return total;
    }
}