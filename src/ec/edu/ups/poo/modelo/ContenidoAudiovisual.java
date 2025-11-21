package ec.edu.ups.poo.modelo;

public abstract class ContenidoAudiovisual {
    private String titulo;
    private int anio;
    private String genero;

    public ContenidoAudiovisual(String titulo, int anio, String genero) {
        this.titulo = titulo;
        this.anio = anio;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public String getGenero() { return genero; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAnio(int anio) { this.anio = anio; }
    public void setGenero(String genero) { this.genero = genero; }


    public abstract String toCSV();

    public String toString() {
        return "Título: " + titulo + " | Año: " + anio + " | Género: " + genero;
    }
}