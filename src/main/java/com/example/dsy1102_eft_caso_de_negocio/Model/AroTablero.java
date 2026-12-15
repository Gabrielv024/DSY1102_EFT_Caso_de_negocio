package com.example.dsy1102_eft_caso_de_negocio.Model;

public class AroTablero extends EquipoBasquet {
    private String materialTablero;
    private boolean esRegulable;

    public AroTablero() {
    }

    public AroTablero(String codigo, String nombre, String marca, int precioBase, int stock, String estado, String rutProovedor, String materialTablero, boolean esRegulable) {
        super(codigo, nombre, marca, precioBase, stock, estado, rutProovedor);
        this.materialTablero = materialTablero;
        this.esRegulable = esRegulable;
    }

    public String getMaterialTablero() {
        return materialTablero;
    }

    public void setMaterialTablero(String materialTablero) {
        this.materialTablero = materialTablero;
    }

    public boolean isEsRegulable() {
        return esRegulable;
    }

    public void setEsRegulable(boolean esRegulable) {
        this.esRegulable = esRegulable;
    }

    @Override
    public int calcularPrecioFinal() {
        int total = precioBase;
        if (esRegulable) {
            total += 25000;
        }
        if (materialTablero.equalsIgnoreCase("Policarbonato")){
            total += 15000;
        }
        return total;
    }
}
