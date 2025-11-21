package ec.edu.ups.poo.modelo;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;

    public Pelicula(String titulo, int anio, String genero, String estudio) {
        super(titulo, anio, genero); 
        this.estudio = estudio;
    }

    public String getEstudio() { return estudio; }
    public void setEstudio(String estudio) { this.estudio = estudio; }

    public String toCSV() {
        return "Pelicula;" + getTitulo() + ";" + getAnio() + ";" + getGenero() + ";" + estudio;
    }

    public String toString() {
        return super.toString() + " | Estudio: " + estudio;
    }
}