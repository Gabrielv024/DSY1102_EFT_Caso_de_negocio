package com.example.dsy1102_eft_caso_de_negocio.Model;

public interface Vendible {
    int calcularPrecioFinal();
    boolean verificarDisponibilidadStock(int cantidad);

}
