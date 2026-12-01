package com.gapplabs;

public class PruebaVentas {
    public static void main(String[] args) {
        Inventario inv = new Inventario();
        inv.agregar("arroz", 10);

        ServicioVentas porCorreo = new ServicioVentas(inv, new CorreoNotificador());
        porCorreo.vender("ana@correo.com", "arroz", 2);

        ServicioVentas porSms = new ServicioVentas(inv, new SmsNotificador());
        porSms.vender("999111222", "arroz", 3);

        ServicioVentas porTelegram = new ServicioVentas(inv, new TelegramNotificador());
        porTelegram.vender("@ana", "arroz", 1);

        System.out.println("Stock final de arroz: " + inv.stock("arroz"));
    }
}