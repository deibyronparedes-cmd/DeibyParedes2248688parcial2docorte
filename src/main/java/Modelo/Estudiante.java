package Modelo;

public class Estudiante extends Persona {
    private String codigo;
    private String carrera;

    // Constructor
    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento,
                      String codigo, String carrera) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.codigo = codigo;
        this.carrera = carrera;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    // Sobreescritura
    @Override
    public String toString() {
        return "Estudiante: " + getNombre() + " - Código: " + codigo;
    }
}