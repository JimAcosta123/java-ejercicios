package com.gapplabs;

public class ServicioVentas {
    private final Inventario inventario;
    private final Notificador notificador;

    public ServicioVentas(Inventario inventario, Notificador notificador) {
        this.inventario = inventario;
        this.notificador = notificador;
    }

    public void vender(String cliente, String producto, int cantidad) {
        inventario.vender(producto, cantidad);
        notificador.enviar(cliente, "Compraste " + cantidad + " de " + producto);
    }
}