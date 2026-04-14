package Modelo;
import java.text.DecimalFormat;
public class Profesor extends Persona {
    private String cedula;
    private String area;
    private double salarioHora;
    private int horasMes;

    // Constructor
    public Profesor(String nombre, String direccion, String telefono, String fechaNacimiento,
                    String cedula, String area, double salarioHora, int horasMes) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasMes = horasMes;
    }

    // Métodos clave
    public double calcularSalario() {
        double salarioBase = salarioHora * horasMes;
        return salarioBase + (salarioBase * 0.30);
    }

    public double calcularPrestaciones() {
        return calcularSalario() * 0.19;
    }

    // Getters y Setters
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public double getSalarioHora() {
        return salarioHora;
    }

    public void setSalarioHora(double salarioHora) {
        this.salarioHora = salarioHora;
    }

    public int getHorasMes() {
        return horasMes;
    }

    public void setHorasMes(int horasMes) {
        this.horasMes = horasMes;
    }

    // Sobreescritura (polimorfismo)
    @Override
    public String toString() {
    DecimalFormat df = new DecimalFormat("#,###");
    return "Profesor: " + getNombre() + 
           " - Salario: $" + df.format(calcularSalario());
}
}