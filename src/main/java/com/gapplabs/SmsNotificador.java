package com.gapplabs;

public class SmsNotificador implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("SMS a " + destino + ": " + mensaje);
    }
}
