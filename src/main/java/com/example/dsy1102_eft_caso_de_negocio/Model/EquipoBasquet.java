package com.example.dsy1102_eft_caso_de_negocio.Model;

public abstract class EquipoBasquet implements Vendible {
    protected String codigo;
    protected  String nombre;
    protected String marca;
    protected int precioBase;
    protected int stock;
    protected String estado;
    protected String rutProovedor;

    public EquipoBasquet() {
    }

    public EquipoBasquet(String codigo, String nombre, String marca, int precioBase, int stock, String estado, String rutProovedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.precioBase = precioBase;
        this.stock = stock;
        this.estado = estado;
        this.rutProovedor = rutProovedor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRutProovedor() {
        return rutProovedor;
    }

    public void setRutProovedor(String rutProovedor) {
        this.rutProovedor = rutProovedor;
    }

    @Override
    public boolean verificarDisponibilidadStock(int cantidad) {
        return cantidad > 0 && cantidad <= this.stock;
    }

    public int getPrecioFinal(){
        return calcularPrecioFinal();
    }


}
