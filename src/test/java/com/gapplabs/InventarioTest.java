package com.gapplabs;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void agregar_sumaStockExistente() {
        Inventario inv = new Inventario();
        inv.agregar("arroz", 10);

        inv.agregar("arroz", 5);

        assertEquals(15, inv.stock("arroz"));
    }

    @Test
    void stock_deProductoInexistente_esCero() {
        Inventario inv = new Inventario();

        assertEquals(0, inv.stock("fideos"));
    }

    @Test
    void vender_todoElStock_dejaCero() {
        Inventario inv = new Inventario();
        inv.agregar("arroz", 10);

        inv.vender("arroz", 10);

        assertEquals(0, inv.stock("arroz"));
    }

    @Test
    void vender_masDeLoQueHay_lanzaExcepcion() {
        Inventario inv = new Inventario();
        inv.agregar("arroz", 2);

        assertThrows(StockInsuficienteException.class,
                () -> inv.vender("arroz", 5));
    }
}