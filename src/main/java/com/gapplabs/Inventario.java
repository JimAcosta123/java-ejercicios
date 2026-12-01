package com.gapplabs;

import java.util.HashMap;
import java.util.Map;

public class Inventario {
    private final Map<String, Integer> stock = new HashMap<>();

    public Map<String, Integer> todos() {
        return Map.copyOf(stock);
    }

    public void agregar(String producto, int cantidad) {
        stock.merge(producto, cantidad, Integer::sum);
    }

    public void vender(String producto, int cantidad) {
        int disponible = stock.getOrDefault(producto, 0);
        if (cantidad > disponible) {
            throw new StockInsuficienteException(producto, cantidad, disponible);
        }
        stock.put(producto, disponible - cantidad);
    }

    public int stock(String producto) {
        return stock.getOrDefault(producto, 0);
    }

    public void listar() {
        for (Map.Entry<String, Integer> e : stock.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
}
