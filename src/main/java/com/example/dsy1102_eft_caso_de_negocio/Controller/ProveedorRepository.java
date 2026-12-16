package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.Proveedor;

import java.util.List;

public class ProveedorRepository {
    private IProveedorDAO dao;

    public ProveedorRepository(IProveedorDAO dao){
        this.dao = dao;
    }

    public List<Proveedor> listarTodos(){
        return dao.listarTodos();
    }

    public boolean guardar(Proveedor p){
        return dao.guardar(p);
    }
}
