package com.gapplabs;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PruebaSet {
    public static void main(String[] args) {
        List<String> correos = List.of("a@x.com", "b@x.com", "a@x.com");
        Set<String> unicos = new HashSet<>(correos);

        System.out.println("Con duplicados: " + correos.size());
        System.out.println("Sin duplicados: " + unicos.size());
        System.out.println(unicos);
    }
}