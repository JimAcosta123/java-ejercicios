package com.gapplabs;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String producto, int pedido, int disponible) {
        super("Stock insuficiente de " + producto
                + ": pediste " + pedido
                + " y hay " + disponible);
    }
}