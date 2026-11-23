package com.gapplabs;

public class ContarVocales {
    public static void main(String[] args) {
        String texto = "hola";
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        System.out.print("Vocales en \"" + texto + "\": " + contador);
    }
}
