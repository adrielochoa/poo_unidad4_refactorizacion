package ec.edu.ups.poo.modelo;

public class Investigador {
    private String nombre;

    public Investigador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String toCSV() {
        return "Investigador;" + nombre;
    }

    
    public String toString() {
        return "Investigador: " + nombre;
    }
}