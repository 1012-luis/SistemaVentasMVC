/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySql {

    private static final String URL =
            "jdbc:mysql://localhost:3306/bd_login_mvc";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        try {
            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Conexión exitosa");
            return conn;

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}