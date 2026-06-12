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
import java.util.ArrayList;
import modelo.Producto;

public class ControlProducto {

    public boolean insertarProducto(Producto producto){

        String sql =
        "INSERT INTO table_producto(nombreProducto,categoria,precio,stock) VALUES(?,?,?,?)";

        try{

            Connection con =
                    ConexionMySql.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, producto.getNombreProducto());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            System.out.println(e.getMessage());

            return false;
        }
    }

    public ArrayList<Producto> listarProductos(){

        ArrayList<Producto> lista =
                new ArrayList<>();

        String sql = "SELECT * FROM table_producto";

        try{

            Connection con =
                    ConexionMySql.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                Producto p =
                        new Producto();

                p.setIdProducto(rs.getInt("idProducto"));
                p.setNombreProducto(rs.getString("nombreProducto"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));

                lista.add(p);
            }

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

        return lista;
    }
    
    
    public boolean actualizarProducto(
        Producto producto){

    String sql =
    "UPDATE table_producto "
    + "SET nombreProducto=?, "
    + "categoria=?, "
    + "precio=?, "
    + "stock=? "
    + "WHERE idProducto=?";

    try{

        Connection con =
                ConexionMySql.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1,
                producto.getNombreProducto());

        ps.setString(2,
                producto.getCategoria());

        ps.setDouble(3,
                producto.getPrecio());

        ps.setInt(4,
                producto.getStock());

        ps.setInt(5,
                producto.getIdProducto());

        return ps.executeUpdate() > 0;

    }catch(Exception e){

        return false;
    }
}
    
    public boolean eliminarProducto(
        int idProducto){

    String sql =
    "DELETE FROM table_producto "
    + "WHERE idProducto=?";

    try{

        Connection con =
                ConexionMySql.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1,idProducto);

        return ps.executeUpdate() > 0;

    }catch(Exception e){

        return false;
    }
}
}