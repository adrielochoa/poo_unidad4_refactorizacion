package ec.edu.ups.poo.controlador;

import ec.edu.ups.poo.modelo.*;
import ec.edu.ups.poo.vista.MenuVista;
import ec.edu.ups.poo.datos.GestionArchivos;
import java.util.List;
import java.util.ArrayList;

public class ContenidoControlador {
    private MenuVista vista;
    private GestionArchivos modeloDatos;
    private List<ContenidoAudiovisual> listaContenidos;

    public ContenidoControlador(MenuVista vista) {
        this.vista = vista;
        this.modeloDatos = new GestionArchivos("contenidos.csv");
        this.listaContenidos = modeloDatos.leerContenidos();
        // Si el archivo no existe o devuelve null, iniciamos lista vacía
        if(this.listaContenidos == null) {
            this.listaContenidos = new ArrayList<>();
        }
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            switch (opcion) {
                case 1: crearPelicula(); break;
                case 2: crearSerie(); break;
                case 3: crearDocumental(); break;
                case 4: vista.mostrarContenidos(listaContenidos); break;
                case 5:
                    modeloDatos.guardarContenidos(listaContenidos);
                    vista.mostrarMensaje("¡Guardado y saliendo!");
                    salir = true;
                    break;
                default:
                    vista.mostrarMensaje("Opción inválida.");
            }
        }
    }

    private void crearPelicula() {
        String t = vista.pedirDato("Título: ");
        int a = vista.pedirInt("Año: ");
        String g = vista.pedirDato("Género: ");
        String e = vista.pedirDato("Estudio: ");
        listaContenidos.add(new Pelicula(t, a, g, e));
    }

    private void crearSerie() {
        String t = vista.pedirDato("Título: ");
        int a = vista.pedirInt("Año: ");
        String g = vista.pedirDato("Género: ");
        int s = vista.pedirInt("Temporadas: ");
        listaContenidos.add(new SerieDeTV(t, a, g, s));
    }

    private void crearDocumental() {
        String t = vista.pedirDato("Título: ");
        int a = vista.pedirInt("Año: ");
        String g = vista.pedirDato("Género: ");
        String tema = vista.pedirDato("Tema: ");
        listaContenidos.add(new Documental(t, a, g, tema));
    }
}