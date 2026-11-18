package com.gapplabs;

public class Factorial {
    public static void main(String[] args) {
        int n = 10;
        long resultado = 1;

        for (int i = 1; i <= n; i++) {
            resultado = resultado * i;
        }

        System.out.println("El factorial de " + n + " es " + resultado);
    }
}
