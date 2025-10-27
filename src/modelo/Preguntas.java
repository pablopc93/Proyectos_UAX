package modelo;

import com.mysql.jdbc.Connection;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Preguntas {
    private int id;
    private String pregunta;
    private String respuestaA;
    private String respuestaB;
    private String respuestaC;
    private String respuestaD;
    private String respuestaCorrecta;

    public Preguntas(String pregunta, String respuestaA, String respuestaB, String respuestaC, String respuestaD, String respuestaCorrecta) {
        this.pregunta = pregunta;
        this.respuestaA = respuestaA;
        this.respuestaB = respuestaB;
        this.respuestaC = respuestaC;
        this.respuestaD = respuestaD;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String generarInsert(Preguntas item){
        Connection con = null;
        String sql = "INSERT INTO preguntas (pregunta,respuestaA,respuestaB,respuestaC,respuestaD,respuestaCorrecta) " +
                "VALUES (?,?,?,?,?,?)"; //el Insert INto para introducir los datos en la base de datos
        try{
            //PreparedStatement se usa para añadir el String sql
            PreparedStatement statement = con.prepareStatement(sql);
            statement.setString(1, pregunta);
            statement.setString(2,respuestaA);
            statement.setString(3,respuestaB);
            statement.setString(4,respuestaC);
            statement.setString(5,respuestaD);
            statement.setString(6,respuestaCorrecta);

            statement.execute();
        } catch (SQLException e) {
            System.err.println("Error al escribir en la base de datos: " + e.getMessage());
        }

        return sql;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getRespuestaA() {
        return respuestaA;
    }

    public void setRespuestaA(String respuestaA) {
        this.respuestaA = respuestaA;
    }

    public String getRespuestaB() {
        return respuestaB;
    }

    public void setRespuestaB(String respuestaB) {
        this.respuestaB = respuestaB;
    }

    public String getRespuestaC() {
        return respuestaC;
    }

    public void setRespuestaC(String respuestaC) {
        this.respuestaC = respuestaC;
    }

    public String getRespuestaD() {
        return respuestaD;
    }

    public void setRespuestaD(String respuestaD) {
        this.respuestaD = respuestaD;
    }

    public String getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public void setRespuestaCorrecta(String respuestaCorrecta) {
        this.respuestaCorrecta = respuestaCorrecta;
    }
}
