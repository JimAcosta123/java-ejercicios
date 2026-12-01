package com.gapplabs;

public class CorreoNotificador implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("Correo a " + destino + ": " +mensaje);
    }
}
