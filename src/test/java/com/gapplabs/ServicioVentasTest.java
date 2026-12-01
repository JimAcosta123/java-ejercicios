package com.gapplabs;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class ServicioVentasTest {

    @Test
    void vender_descuentaInventarioYNotificaAlCliente() {
        // Arrange (preparar)
        Inventario inventarioFalso = mock(Inventario.class);
        Notificador notificadorFalso = mock(Notificador.class);
        ServicioVentas servicio = new ServicioVentas(inventarioFalso, notificadorFalso);

        // Act (ejecutar)
        servicio.vender("Ana", "arroz", 3);

        // Assert (verificar) 
        verify(inventarioFalso).vender("arroz", 3);
        verify(notificadorFalso).enviar("Ana", "Compraste 3 de arroz");
    }
}