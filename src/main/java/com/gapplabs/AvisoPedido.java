package com.gapplabs;

public class AvisoPedido {
    private final Notificador notificador;

    public AvisoPedido(Notificador notificador) {
        this.notificador = notificador;
    }

    public void pedidoListo(String cliente) {
        notificador.enviar(cliente, "Tu pedido esta listo");
    }
}
