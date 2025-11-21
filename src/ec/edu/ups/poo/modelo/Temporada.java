package ec.edu.ups.poo.modelo;

public class Temporada {
    private int numero;

    public Temporada(int numero) {
        this.numero = numero;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public String toCSV() {
        return "Temporada;" + numero;
    }

    public String toString() {
        return "Temporada #" + numero;
    }
}