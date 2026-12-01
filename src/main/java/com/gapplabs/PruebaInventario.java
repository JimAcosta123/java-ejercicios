package com.gapplabs;

public class PruebaInventario {
    public static void main(String[] args) {
        Inventario inv = new Inventario();
        inv.agregar("arroz", 10);
        inv.agregar("azúcar", 5);
        inv.vender("arroz", 3);
        inv.agregar("arroz", 2);
        try {
            inv.vender("arroz", 100);
        } catch (StockInsuficienteException e) {
            System.out.println("No se pudo vender: " + e.getMessage());
        }

        ImpresorInventario impresor = new ImpresorInventario();
        impresor.imprimir(inv.todos());
        System.out.println("Stock de arroz: " + inv.stock("arroz"));
    }

}