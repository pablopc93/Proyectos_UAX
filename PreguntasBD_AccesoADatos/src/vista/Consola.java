package vista;

import java.util.List;

public class Consola {
    //he utilizado la mitad de mi clase consola del ejercicio1 de ficheros

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String leerString(String mensaje) {
        System.out.print(mensaje);
        return Escaner.leerLinea(); // usa Escaner para leer
    }

    public static int leerInt(String mensaje) {
        System.out.print(mensaje);
        return Escaner.leerInt(); // usa Escaner para leer
    }

    // Mostrar preguntas
    public void mostrarPreguntas(List<String> preguntas) {
        for (int i = 0; i < preguntas.size(); i++) {
            System.out.println(preguntas.get(i));
        }
    }
}
