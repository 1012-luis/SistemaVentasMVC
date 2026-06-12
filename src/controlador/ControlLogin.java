/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import conexion.ConexionMySql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ControlLogin {

    public boolean validarLogin(String usuario, String password) {

        String sql = "SELECT * FROM table_vendedor "
                   + "WHERE nombreVendedor=? AND password=?";

        try {

            Connection con = ConexionMySql.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
}