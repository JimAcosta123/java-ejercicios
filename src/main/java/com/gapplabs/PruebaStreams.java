package com.gapplabs;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Comparator;
import java.util.Optional;


public class PruebaStreams {

    record Producto(String nombre, String categoria, double precio) {}

    public static void main(String[] args) {
        List<Producto> ps = List.of(
                new Producto("Arroz", "abarrotes", 4.5),
                new Producto("Laptop", "tecnología", 2500),
                new Producto("Mouse", "tecnología", 60));

        List<String> caros = ps.stream()
                .filter(p -> p.precio() > 50)
                .map(Producto::nombre)
                .sorted()
                .toList();

        System.out.println("Productos caros: " + caros);

        Map<String, Double> totalPorCategoria = ps.stream()
                .collect(Collectors.groupingBy(
                        Producto::categoria,
                        Collectors.summingDouble(Producto::precio)));

        System.out.println("Total por categoría: " + totalPorCategoria);

        Optional<Producto> masBarato = ps.stream()
                .min(Comparator.comparingDouble(Producto::precio));

        System.out.println("Más barato: " + masBarato.map(Producto::nombre).orElse("sin datos"));

    }
}