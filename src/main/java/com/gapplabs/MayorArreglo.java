package com.gapplabs;

public class MayorArreglo {
    public static void main(String[] args) {
        int[] numeros = {14, 18, 9, 16};
        int mayor = numeros[0];

        for (int i =1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.print("El mayor es: " + mayor);
    }
}
