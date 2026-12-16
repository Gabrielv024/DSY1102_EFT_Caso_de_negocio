package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO implements IEquipoDAO{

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
                    String rutProveedor = rs.getString("rut_proveedor");

                    EquipoBasquet eq = null;
                    if (tipo.equals("Balon")){
                        eq = new BalonOficial(
                                codigo,
                                nombre,
                                marca,
                                precioBase,
                                stock,
                                estado,
                                rutProveedor,
                                rs.getInt("numero_balon"),
                                rs.getString("superficie"));
                    } else if (tipo.equals("Aro")) {
                        eq = new AroTablero(
                                codigo,
                                nombre,
                                marca,
                                precioBase,
                                stock,
                                estado,
                                rutProveedor,
                                rs.getString("material_tablero"),
                                rs.getBoolean("es_regulable"));
                    } else if (tipo.equals("Accesorio")) {
                        eq = new AccesorioEntrenamiento(
                                codigo,
                                nombre,
                                marca,
                                precioBase,
                                stock,
                                estado,
                                rutProveedor,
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

    public boolean guardarBalon(BalonOficial b) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "insert into equipo_basquet (codigo, tipo_equipo, nombre, marca, precio_base, stock, estado, rut_proveedor, numero_balon, superficie)" + "values (?, 'Balon', ?,?,?,?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, b.getCodigo());
                pst.setString(2, b.getNombre());
                pst.setString(3, b.getMarca());
                pst.setInt(4, b.getPrecioBase());
                pst.setInt(5, b.getStock());
                pst.setString(6, b.getEstado());
                pst.setString(7, b.getRutProveedor());
                pst.setInt(8, b.getNumeroBalon());
                pst.setString(9, b.getSuperficie());
                return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error al guardar balón " + e.getMessage());
            return false;
        }
    }

    public boolean guardarAro(AroTablero a) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "insert into equipo_basquet (codigo, tipo_equipo, nombre, marca, precio_base, stock, estado, rut_proveedor, material_tablero, es_regulable) " + "values (?, 'Aro', ?,?,?,?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, a.getCodigo());
            pst.setString(2, a.getNombre());
            pst.setString(3, a.getMarca());
            pst.setInt(4, a.getPrecioBase());
            pst.setInt(5, a.getStock());
            pst.setString(6, a.getEstado());
            pst.setString(7, a.getRutProveedor());
            pst.setString(8, a.getMaterialTablero());
            pst.setBoolean(9, a.isEsRegulable());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar aro ");
            return false;
        }
    }

    public boolean guardarAccesorio(AccesorioEntrenamiento ac) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "insert into equipo_basquet (codigo, tipo_equipo, nombre, marca, precio_base, stock, estado, rut_proveedor, tipo_accesorio, cantidad_piezas)" + "values (?, 'Accesorio', ?,?,?,?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, ac.getCodigo());
            pst.setString(2, ac.getNombre());
            pst.setString(3, ac.getMarca());
            pst.setInt(4, ac.getPrecioBase());
            pst.setInt(5, ac.getStock());
            pst.setString(6, ac.getEstado());
            pst.setString(7, ac.getRutProveedor());
            pst.setString(8, ac.getTipoAccesorio());
            pst.setInt(9, ac.getCantidadPiezas());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar accesorio ");
            return false;
        }


    }

    public boolean actualizar(EquipoBasquet eq) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "update equipo_basquet set nombre=?, marca=?, precio_base=?, stock=?, estado=?, rut_proveedor=? where codigo=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, eq.getNombre());
            pst.setString(2, eq.getMarca());
            pst.setInt(3, eq.getPrecioBase());
            pst.setInt(4, eq.getStock());
            pst.setString(5, eq.getEstado());
            pst.setString(6, eq.getRutProveedor());
            pst.setString(7, eq.getCodigo());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar accesorio ");
            return false;
        }
    }

    public boolean eliminar(String codigo) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "delete from equipo_basquet where codigo =?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, codigo);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar");
            return false;
        }
    }

    public int contarPorProveedor(String rutProvedoor) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select count(*) from equipo_basquet where rut_proveedor =?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, rutProvedoor);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Error al contar proveedor");
        }
        return 0;
    }

    public int contarActivosPorTipo(String tipoEquipo) {
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select count(*) from equipo_basquet where tipo_equipo=? and estado <> 'Vendido'";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, tipoEquipo);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Error al contar proveedor");
        }
        return 0;
    }
}
