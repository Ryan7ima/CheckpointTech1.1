package br.com.checkpointtech.dal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ModuloConexao {
    //Método responsavel por estabelecer a conexão com o banco
public static Connection conector() throws SQLException{
    String url = "jdbc:mysql://localhost:3306/dbinfox?useSSL=false&serverTimezone=UTC";
    String user ="root";
    String password = "Benvindo1@";

    return DriverManager.getConnection(url, user, password);
}
}
