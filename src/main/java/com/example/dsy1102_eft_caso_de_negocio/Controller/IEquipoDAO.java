package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.AccesorioEntrenamiento;
import com.example.dsy1102_eft_caso_de_negocio.Model.AroTablero;
import com.example.dsy1102_eft_caso_de_negocio.Model.BalonOficial;
import com.example.dsy1102_eft_caso_de_negocio.Model.EquipoBasquet;

import java.util.List;

public interface IEquipoDAO {
    List<EquipoBasquet> listarTodos();
    boolean guardarBalon(BalonOficial b);
    boolean guardarAro(AroTablero a);
    boolean guardarAccesorio(AccesorioEntrenamiento ac);
    boolean actualizar(EquipoBasquet rutProveedor);
    boolean eliminar(String codigo);
    int contarPorProveedor(String rutProveedor);
    int contarActivosPorTipo(String tipoEquipo);
}
