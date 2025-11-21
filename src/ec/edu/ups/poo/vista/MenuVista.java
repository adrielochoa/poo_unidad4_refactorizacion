package ec.edu.ups.poo.vista;

import ec.edu.ups.poo.modelo.ContenidoAudiovisual;
import java.util.List;
import java.util.Scanner;

public class MenuVista {
    private Scanner scanner;

    public MenuVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println("\n=== SISTEMA AUDIOVISUAL ===");
        System.out.println("1. Agregar Película");
        System.out.println("2. Agregar Serie");
        System.out.println("3. Agregar Documental");
        System.out.println("4. Ver lista");
        System.out.println("5. Guardar y Salir");
        System.out.print("Elige una opción: ");
    }

    public int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (Exception e) {
            return 0;
        }
    }

    public String pedirDato(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public int pedirInt(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }

    public void mostrarContenidos(List<ContenidoAudiovisual> lista) {
        System.out.println("\n--- RESULTADOS ---");
        for (ContenidoAudiovisual c : lista) {
            System.out.println(c.toString());
        }
    }
    
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}