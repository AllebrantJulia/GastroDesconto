package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public Connection getConexao() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gastrodesconto",
                "root",
                "Ajpj2806"
            );

            return conn;

        } catch (Exception e) {

            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }
}