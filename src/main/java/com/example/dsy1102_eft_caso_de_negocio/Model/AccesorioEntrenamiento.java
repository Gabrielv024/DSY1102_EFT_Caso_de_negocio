package com.example.dsy1102_eft_caso_de_negocio.Model;

public class AccesorioEntrenamiento extends EquipoBasquet {
    private String tipoAccesorio;
    private int cantidadPiezas;

    public AccesorioEntrenamiento() {
    }

    public AccesorioEntrenamiento(String codigo, String nombre, String marca, int precioBase, int stock, String estado, String rutProovedor, String tipoAccesorio, int cantidadPiezas) {
        super(codigo, nombre, marca, precioBase, stock, estado, rutProovedor);
        this.tipoAccesorio = tipoAccesorio;
        this.cantidadPiezas = cantidadPiezas;
    }

    public String getTipoAccesorio() {
        return tipoAccesorio;
    }

    public void setTipoAccesorio(String tipoAccesorio) {
        this.tipoAccesorio = tipoAccesorio;
    }

    public int getCantidadPiezas() {
        return cantidadPiezas;
    }

    public void setCantidadPiezas(int cantidadPiezas) {
        this.cantidadPiezas = cantidadPiezas;
    }

    @Override
    public int calcularPrecioFinal() {
        return precioBase + (500 * cantidadPiezas);
    }
}
