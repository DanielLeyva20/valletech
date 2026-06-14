package com.valletech.util;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    // ⚙️ Cambia PASSWORD si tu MySQL tiene contraseña
    private static final String URL      = "jdbc:mysql://localhost:3306/valletech_db" +
                                           "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER     = "root";
    private static final String PASSWORD = "1234";   //

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "No se pudo conectar a la base de datos.\n" + e.getMessage(),
                "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
