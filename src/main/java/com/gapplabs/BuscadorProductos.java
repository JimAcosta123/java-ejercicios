package com.gapplabs;

import java.util.List;
import java.util.Optional;

public class BuscadorProductos {

    record Producto(String nombre, String categoria, double precio) {}

    static Optional<Producto> buscarPorNombre(List<Producto> lista, String nombre) {
        return lista.stream()
                .filter(p -> p.nombre().equalsIgnoreCase(nombre))
                .findFirst();
    }

    public static void main(String[] args) {
        List<Producto> ps = List.of(
                new Producto("Arroz", "abarrotes", 4.5),
                new Producto("Laptop", "tecnología", 2500),
                new Producto("Mouse", "tecnología", 60));

        // Caso 1: el producto existe
        Producto laptop = buscarPorNombre(ps, "laptop")
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        System.out.println("Encontrado: " + laptop);

        // Caso 2: el producto NO existe
        try {
            buscarPorNombre(ps, "teclado")
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}