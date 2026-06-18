package com.tiendaonline.producto;

public class ProductoEspecifico extends Producto {

    public ProductoEspecifico(String nombre, double precio, int stock, String categoria) {
        super(nombre, precio, stock, categoria);
    }

    @Override
    public void actualizarStock(int cantidad) {
        this.setStock(this.getStock() + cantidad);
    }
}