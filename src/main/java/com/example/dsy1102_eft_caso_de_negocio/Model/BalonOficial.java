package com.example.dsy1102_eft_caso_de_negocio.Model;

public class BalonOficial extends EquipoBasquet {
    private int numeroBalon;
    private String superficie;

    public BalonOficial(String codigo, String nombre, String marca, int precioBase, int stock, String estado, String rutProv, int numeroBalon, String superficie) {
    }

    public BalonOficial(String codigo, String nombre, String marca, int precioBase, int stock, String estado, String rutProovedor, String superficie, int numeroBalon) {
        super(codigo, nombre, marca, precioBase, stock, estado, rutProovedor);
        this.superficie = superficie;
        this.numeroBalon = numeroBalon;
    }

    public int getNumeroBalon() {
        return numeroBalon;
    }

    public void setNumeroBalon(int numeroBalon) {
        this.numeroBalon = numeroBalon;
    }

    public String getSuperficie() {
        return superficie;
    }

    public void setSuperficie(String superficie) {
        this.superficie = superficie;
    }

    @Override
    public int calcularPrecioFinal() {
        int total = precioBase;
        if (superficie.equalsIgnoreCase("Indoor")){
            total += 8000;
        } else if (numeroBalon == 7) {
            total += 2000;
        }
        return  total;
    }
}
