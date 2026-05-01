package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Conexion {

    private static Map<String, String> env = cargarEnv();

    private static Map<String, String> cargarEnv() {
        Map<String, String> map = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(".env"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("=", 2);
                if (partes.length == 2) {
                    map.put(partes[0], partes[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo .env: " + e.getMessage());
        }
        return map;
    }

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(
                env.get("DB_URL"),
                env.get("DB_USER"),
                env.get("DB_PASSWORD")
            );
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}