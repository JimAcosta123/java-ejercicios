package com.gapplabs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PruebaComparator {

    record Producto(String nombre, String categoria, double precio) {}

    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop", "tecnología", 2500));
        productos.add(new Producto("Arroz", "abarrotes", 4.5));
        productos.add(new Producto("Mouse", "tecnología", 60));
        productos.add(new Producto("Azúcar", "abarrotes", 3.8));

        productos.sort(
                Comparator.comparing(Producto::categoria)
                        .thenComparing(Producto::precio)
        );

        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}