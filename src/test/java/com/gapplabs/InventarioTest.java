package com.gapplabs;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InventarioTest {

    @Test
    void vender_descuentaStock() {
        // Arrange
        Inventario inv = new Inventario();
        inv.agregar("arroz", 10);

        // Act
        inv.vender("arroz", 3);

        // Assert
        assertEquals(7, inv.stock("arroz"));
    }
}