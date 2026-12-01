package com.gapplabs;

import java.util.Map;

public class ImpresorInventario {

    public void imprimir(Map<String, Integer> stock) {

        for (Map.Entry<String, Integer> e : stock.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }

    }
}