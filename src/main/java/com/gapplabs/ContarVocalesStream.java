package com.gapplabs;

public class ContarVocalesStream {
    public static void main(String[] args) {
        String texto = "programacion";

        long contador = texto.chars()
                .filter(c -> "aeiou".indexOf(c) >= 0)
                .count();

        System.out.println("Vocales en \"" + texto + "\": " + contador);
    }
}