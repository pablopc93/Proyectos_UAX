import modelo.Preguntas;
import util.DBConection;

import java.nio.channels.FileChannel;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        try{
            Connection con = DBConection.getConnection();
        } catch (SQLException e) {
            System.err.println("Error al conectar en la base de datos: " + e.getMessage());
        }
    }
}