package com.gapplabs;

import java.util.ArrayList;
import java.util.List;

public class PruebaCuentas {
    public static void main(String[] args) {
        List<Cuenta> cuentas = new ArrayList<>();
        cuentas.add(new CuentaAhorros());
        cuentas.add(new CuentaCorriente());

        for (Cuenta c : cuentas) {
            c.depositar(100);
            System.out.println("Saldo: " + c.getSaldo()
                    + " | Comision: " + c.comisionMensual());
        }
    }
}
