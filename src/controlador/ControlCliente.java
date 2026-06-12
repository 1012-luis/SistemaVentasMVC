/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import conexion.ConexionMySql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import modelo.Cliente;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ControlCliente {

    public boolean insertarCliente(Cliente cliente) {

        String sql =
                "INSERT INTO table_cliente "
                + "(nombreCliente,apellidoCliente,telefono) "
                + "VALUES(?,?,?)";

        try {

            Connection con =
                    ConexionMySql.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    cliente.getNombreCliente());

            ps.setString(2,
                    cliente.getApellidoCliente());

            ps.setString(3,
                    cliente.getTelefono());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());

            return false;
        }
    }
    
    
    public ArrayList<Cliente> listarClientes() {

    ArrayList<Cliente> lista = new ArrayList<>();

    String sql = "SELECT * FROM table_cliente";

    try {

        Connection con = ConexionMySql.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Cliente cliente = new Cliente();

            cliente.setIdCliente(rs.getInt("idCliente"));
            cliente.setNombreCliente(rs.getString("nombreCliente"));
            cliente.setApellidoCliente(rs.getString("apellidoCliente"));
            cliente.setTelefono(rs.getString("telefono"));

            lista.add(cliente);
        }

    } catch (Exception e) {

        System.out.println("Error: " + e.getMessage());

    }

    return lista;
}
    
    
    public boolean eliminarCliente(int idCliente){

    String sql =
            "DELETE FROM table_cliente WHERE idCliente=?";

    try{

        Connection con =
                ConexionMySql.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, idCliente);

        return ps.executeUpdate() > 0;

    }catch(Exception e){

        System.out.println(e.getMessage());

        return false;
    }

    }
    
    
    public boolean actualizarCliente(Cliente cliente){

    String sql =
            "UPDATE table_cliente "
            + "SET nombreCliente=?, "
            + "apellidoCliente=?, "
            + "telefono=? "
            + "WHERE idCliente=?";

    try{

        Connection con =
                ConexionMySql.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1,
                cliente.getNombreCliente());

        ps.setString(2,
                cliente.getApellidoCliente());

        ps.setString(3,
                cliente.getTelefono());

        ps.setInt(4,
                cliente.getIdCliente());

        return ps.executeUpdate() > 0;

    }catch(Exception e){

        System.out.println(e.getMessage());

        return false;
    }
    }
}