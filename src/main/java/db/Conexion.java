package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/pos_db";
    private static final String USER = "root";
    private static final String  PASSWORD = "12345";
    
    public static Connection getConexion() throws SQLException{
        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        catch(SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
            return null;
        }
    }


}