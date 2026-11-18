package com.gapplabs;

public class InvertirCadena {
    public static void main (String[] args) {
        String texto = "hola";
        String invertida = "";

        for (int i = texto.length() -1; i >= 0 ; i--) {
            invertida = invertida + texto.charAt(i);
        }

        System.out.println("Original: " + texto);
        System.out.print("Invertida: " + invertida);
    }
}
