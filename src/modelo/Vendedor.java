/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

public class Vendedor {

    private int idVendedor;
    private String nombreVendedor;
    private String password;

    public Vendedor() {
    }

    public Vendedor(int idVendedor, String nombreVendedor, String password) {
        this.idVendedor = idVendedor;
        this.nombreVendedor = nombreVendedor;
        this.password = password;
    }

    public int getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(int idVendedor) {
        this.idVendedor = idVendedor;
    }

    public String getNombreVendedor() {
        return nombreVendedor;
    }

    public void setNombreVendedor(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}