/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import conexion.ConexionMySql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import modelo.Venta;

public class ControlVenta {

    public int guardarVenta(Venta venta){

        int idGenerado = 0;

        String sql =
        "INSERT INTO table_venta(idCliente,fecha,total) "
        + "VALUES(?,NOW(),?)";

        try{

            Connection con =
                    ConexionMySql.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1,
                    venta.getIdCliente());

            ps.setDouble(2,
                    venta.getTotal());

            ps.executeUpdate();

            java.sql.ResultSet rs =
                    ps.getGeneratedKeys();

            if(rs.next()){

                idGenerado =
                        rs.getInt(1);
            }

        }catch(Exception e){

            System.out.println(
                    e.getMessage());
        }

        return idGenerado;
    }
    
    
    public boolean guardarDetalleVenta(

        int idVenta,
        int idProducto,
        int cantidad,
        double precio,
        double subtotal){

    String sql =
    "INSERT INTO table_detalle_venta("
    + "idVenta,idProducto,"
    + "cantidad,precio,subtotal)"
    + "VALUES(?,?,?,?,?)";

    try{

        Connection con =
                ConexionMySql.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1,idVenta);
        ps.setInt(2,idProducto);
        ps.setInt(3,cantidad);
        ps.setDouble(4,precio);
        ps.setDouble(5,subtotal);

        return ps.executeUpdate() > 0;

    }catch(Exception e){

        return false;
    }
}
}