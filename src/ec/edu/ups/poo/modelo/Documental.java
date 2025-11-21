package ec.edu.ups.poo.modelo;

public class Documental extends ContenidoAudiovisual {
    private String tema;

    public Documental(String titulo, int anio, String genero, String tema) {
        super(titulo, anio, genero);
        this.tema = tema;
    }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    
    public String toCSV() {
        return "Documental;" + getTitulo() + ";" + getAnio() + ";" + getGenero() + ";" + tema;
    }

    public String toString() {
        return super.toString() + " | Tema: " + tema;
    }
}