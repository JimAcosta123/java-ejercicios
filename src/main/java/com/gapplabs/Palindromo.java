package com.gapplabs;

public class Palindromo {
    public static void main(String[] args) {
        String texto = "reconocer";
        String invertida = "";

        for (int i = texto.length() - 1 ; i >= 0; i--) {
            invertida = invertida + texto.charAt(i);
        }

        if(texto.equals(invertida)) {
            System.out.print(texto + " es palindromo");
        } else {
            System.out.print(texto + " no es palindromo");

        }
    }
}
