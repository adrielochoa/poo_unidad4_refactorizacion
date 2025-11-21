package ec.edu.ups.poo.datos;

import ec.edu.ups.poo.modelo.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionArchivos {
    private String rutaArchivo;

    public GestionArchivos(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public boolean guardarContenidos(List<ContenidoAudiovisual> lista) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (ContenidoAudiovisual contenido : lista) {
                writer.write(contenido.toCSV());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error guardando: " + e.getMessage());
            return false;
        }
    }

    public List<ContenidoAudiovisual> leerContenidos() {
        List<ContenidoAudiovisual> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) return lista;

        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length < 2) continue; 
                
                String tipo = datos[0];
                try {
                    if (tipo.equals("Pelicula")) {
                         lista.add(new Pelicula(datos[1], Integer.parseInt(datos[2]), datos[3], datos[4]));
                    } else if (tipo.equals("Serie")) {
                         lista.add(new SerieDeTV(datos[1], Integer.parseInt(datos[2]), datos[3], Integer.parseInt(datos[4])));
                    } else if (tipo.equals("Documental")) {
                         lista.add(new Documental(datos[1], Integer.parseInt(datos[2]), datos[3], datos[4]));
                    } 
                    else if (tipo.equals("Actor")) {
                         System.out.println("--> Actor detectado en archivo: " + datos[1]);
                    } else if (tipo.equals("Investigador")) {
                         System.out.println("--> Investigador detectado: " + datos[1]);
                    }
                } catch (Exception e) {               
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo: " + e.getMessage());
        }
        return lista;
    }
}