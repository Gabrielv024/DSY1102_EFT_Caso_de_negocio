package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {

    public List<EquipoBasquet> listarTodos() {
        List<EquipoBasquet> lista = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select * from equipo_basquet";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    String codigo = rs.getString("codigo");
                    String tipo = rs.getString("tipo_equipo");
                    String nombre = rs.getString("nombre");
                    String marca = rs.getString("marca");
                    int precioBase = rs.getInt("precio_base");
                    int stock = rs.getInt("stock");
                    String estado = rs.getString("estado");
                    String rutProv = rs.getString("rut_proveedor");

                    EquipoBasquet eq = null;
                    if (tipo.equals("BALON")){
                        eq = new BalonOficial(
                                codigo,
                                nombre,
                                marca,
                                precioBase,
                                stock,
                                estado,
                                rutProv,
                                rs.getInt("numero_balon"),
                                rs.getString("superficie"));
                    } else if (tipo.equals("ARO")) {
                        eq = new AroTablero(
                                codigo,
                                nombre,
                                marca,
                                precioBase,
                                stock,
                                estado,
                                rutProv,
                                rs.getString("material_tablero"),
                                rs.getBoolean("es_regulable"));
                    } else if (tipo.equals("ACCESORIO")) {
                        eq = new AccesorioEntrenamiento(
                                codigo,
                                nombre,
                                marca,
                                precioBase,
                                stock,
                                estado,
                                rutProv,
                                rs.getString("tipo_accesorio"),
                                rs.getInt("cantidad_piezas"));
                    }
                    if (eq != null) lista.add(eq);
                }
            } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }


}
