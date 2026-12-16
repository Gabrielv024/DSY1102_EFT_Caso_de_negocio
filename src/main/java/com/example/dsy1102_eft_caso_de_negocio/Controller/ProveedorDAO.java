package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO implements IProveedorDAO{

    public List<Proveedor> listarTodos(){
        List<Proveedor> lista = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select * from proveedor";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery(); {

            while (rs.next()){
                lista.add(new Proveedor(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                ));
            }
            }
        }catch (SQLException e) {
            System.out.println("Error al listar proveedores: "+ e.getMessage());
        }
        return lista;
    }

    public boolean guardar(Proveedor p) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "insert into proveedor (rut, nombre, telefono) values (?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            {
                pst.setString(1, p.getRut());
                pst.setString(2, p.getNombre());
                pst.setString(3, p.getTelefono());
                return pst.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al guardar proveedor: " + e.getMessage());
            return false;
        }
    }
}
