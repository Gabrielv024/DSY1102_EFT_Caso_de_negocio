package com.example.dsy1102_eft_caso_de_negocio.Model;

public class BalonOficial extends EquipoBasquet {
    private int numeroBalon;
    private String superficie;

    public BalonOficial(String codigo, String nombre, String marca, int precioBase, int stock, String estado, String rutProveedor, int numeroBalon, String superficie) {
        super(codigo, nombre, marca, precioBase, stock, estado, rutProveedor);
        this.numeroBalon = numeroBalon;
        this.superficie = superficie;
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
