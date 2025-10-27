package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConection {
    private static final String URL = "jdbc:mysql://localhost:3306/preguntas_ad?useSSL=false&serverTimezone=UTC"; //URL de la base de datos
    private static final String USER ="root"; //el usuario que tengo
    private static final String PASSWORD="";
    private static Connection connection = null;

    private DBConection(){}

    public static Connection getConnection() throws SQLException {
        //para poder conectarme a la base de datos
        if (connection == null ||connection.isClosed()){
            connection = DriverManager.getConnection(URL,USER,PASSWORD);
        }
        System.out.println("Me he conectado");
        return connection;
    }
}
