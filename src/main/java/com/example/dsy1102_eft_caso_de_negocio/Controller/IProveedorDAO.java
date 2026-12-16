package com.example.dsy1102_eft_caso_de_negocio.Controller;

import com.example.dsy1102_eft_caso_de_negocio.Model.Proveedor;

import java.util.List;

public interface IProveedorDAO {
    List<Proveedor> listarTodos();
    boolean guardar(Proveedor p);
}
