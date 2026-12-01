package com.gapplabs;

public class PruebaNotificadores {
    public static void main(String[] args) {
        AvisoPedido porCorreo = new AvisoPedido(new CorreoNotificador());
        AvisoPedido porSms = new AvisoPedido(new SmsNotificador());

        porCorreo.pedidoListo("ana@correo.com");
        porSms.pedidoListo("999111222");
    }
}
