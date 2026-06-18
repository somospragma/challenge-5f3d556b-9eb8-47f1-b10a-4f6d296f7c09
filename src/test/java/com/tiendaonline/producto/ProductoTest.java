package com.tiendaonline.producto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProductoTest {

    @Test
    public void testActualizarStock() {
        ProductoEspecifico producto = new ProductoEspecifico("Camisa", 20.0, 10, "Ropa");
        producto.actualizarStock(5);
        Assertions.assertEquals(15, producto.getStock());
    }
}