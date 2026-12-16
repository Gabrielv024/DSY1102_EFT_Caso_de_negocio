package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.AccesorioEntrenamiento;
import com.example.dsy1102_eft_caso_de_negocio.Model.AroTablero;
import com.example.dsy1102_eft_caso_de_negocio.Model.BalonOficial;
import com.example.dsy1102_eft_caso_de_negocio.Model.EquipoBasquet;
import javafx.scene.control.Label;

import java.util.List;

public class EquipoRepository {
    private IEquipoDAO dao;

    public EquipoRepository(IEquipoDAO dao){
        this.dao = dao;
    }

    public List<EquipoBasquet> listarTodos(){
        return dao.listarTodos();
    }

    public boolean guardarBalon(BalonOficial b){
        return dao.guardarBalon(b);
    }

    public boolean guardarAro(AroTablero a){
        return dao.guardarAro(a);
    }

    public boolean guardarAccesorio(AccesorioEntrenamiento ac){
        return dao.guardarAccesorio(ac);
    }

    public boolean actualizar(EquipoBasquet eq){
        return dao.actualizar(eq);
    }

    public boolean eliminar(String codigo){
        return dao.eliminar(codigo);
    }

    public int contarPorProveedor(String rutProveedor){
        return dao.contarPorProveedor(rutProveedor);
    }

    public int contarActivosPorTipo(String tipoEquipo){
        return dao.contarActivosPorTipo(tipoEquipo);
    }
}
