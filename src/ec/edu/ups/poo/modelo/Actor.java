package ec.edu.ups.poo.modelo;

public class Actor {
    private String nombre;

    public Actor(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String toCSV() {
        return "Actor;" + nombre;
    }

    public String toString() {
        return "Actor: " + nombre;
    }
}