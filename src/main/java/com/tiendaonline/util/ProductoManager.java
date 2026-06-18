package com.tiendaonline.util;

import com.tiendaonline.producto.Producto;
import java.util.ArrayList;
import java.util.List;

public class ProductoManager {
    private List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void actualizarStock(String nombre, int cantidad) {
        for (Producto producto : productos) {
            if (producto.getNombre().equals(nombre)) {
                producto.actualizarStock(cantidad);
            }
        }
    }

    public List<Producto> consultarProductosPorCategoria(String categoria) {
        List<Producto> productosEnCategoria = new ArrayList<>();
        for (Producto producto : productos) {
            if (producto.getCategoria().equals(categoria)) {
                productosEnCategoria.add(producto);
            }
        }
        return productosEnCategoria;
    }
}