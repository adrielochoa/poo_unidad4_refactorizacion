package ec.edu.ups.poo;

import ec.edu.ups.poo.vista.MenuVista;
import ec.edu.ups.poo.controlador.ContenidoControlador;

public class Main {
    public static void main(String[] args) {
        MenuVista vista = new MenuVista();
        ContenidoControlador controlador = new ContenidoControlador(vista);
        controlador.iniciar();
    }
}