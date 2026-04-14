package Modelo;

public class Estudiante extends Persona {
    private String codigo;
    private String carrera;

 
    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento,
                      String codigo, String carrera) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.codigo = codigo;
        this.carrera = carrera;
    }

    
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

    
    @Override
    public String toString() {
        return "Estudiante: " + getNombre() + " - Código: " + codigo;
    }
}