package com.gapplabs;

public class TelegramNotificador implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("Telegram a " + destino + ": " + mensaje);
    }
}