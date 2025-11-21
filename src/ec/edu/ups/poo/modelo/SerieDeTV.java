package ec.edu.ups.poo.modelo;

public class SerieDeTV extends ContenidoAudiovisual {
    private int numeroTemporadas;

    public SerieDeTV(String titulo, int anio, String genero, int numeroTemporadas) {
        super(titulo, anio, genero);
        this.numeroTemporadas = numeroTemporadas;
    }

    public int getNumeroTemporadas() { return numeroTemporadas; }
    public void setNumeroTemporadas(int numeroTemporadas) { this.numeroTemporadas = numeroTemporadas; }

    public String toCSV() {
        return "Serie;" + getTitulo() + ";" + getAnio() + ";" + getGenero() + ";" + numeroTemporadas;
    }

    
    public String toString() {
        return super.toString() + " | Temporadas: " + numeroTemporadas;
    }
}