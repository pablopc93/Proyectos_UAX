package fichero;

import modelo.Preguntas;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Fichero {
    //metodo para leer el fichero
    public static List<Preguntas> leerFichero(){
        List<Preguntas> listaPreguntas = new ArrayList<>();
        FileReader fichero = null;
        BufferedReader lector = null;
        String ruta = "src/repositorio/preguntas.txt";
        String linea;
        String[] separador;

        try{
            fichero = new FileReader(ruta);
            lector = new BufferedReader(fichero);

            while ((linea = lector.readLine()) != null){
                separador = linea.split(";");

                listaPreguntas.add(new Preguntas(separador[0],separador[1],separador[2],separador[3],separador[4],separador[5]));
            }
            System.out.println("Fichero leido");
        }catch (IOException e){
            System.err.println("Error al leer el fichero" + e.getMessage());
        }finally {
            try{
                if (fichero != null){
                    fichero.close();
                }
                if(lector != null){
                    lector.close();
                }
            }catch (IOException e){
                System.err.println("Error al cerrar fichero: " +e.getMessage());
            }
        }

        return listaPreguntas;
    }


}
