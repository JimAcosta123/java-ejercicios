# Java Ejercicios

Ejercicios de Java que voy haciendo mientras aprendo, siguiendo la guía "Ruta Dev Java". Cada ejercicio practica un concepto distinto, desde lo básico hasta pruebas automáticas.

## Tecnologías

- Java 17
- Maven
- JUnit 5 y Mockito (pruebas)
- Git y GitHub

## Contenido

### Ejercicios básicos
- FizzBuzz
- Factorial
- Número primo
- Invertir cadena
- Palíndromo
- Mayor de un arreglo
- Contar vocales

### Programación orientada a objetos
- Cuentas bancarias: clase abstracta `Cuenta`, con `CuentaAhorros` y `CuentaCorriente`
- Interfaces: `Notificador`, con `CorreoNotificador` y `SmsNotificador`

### Colecciones
- Inventario con `Map`
- Uso de `Set` y `Comparator`

### Excepciones
- `StockInsuficienteException`
- Lectura de archivos con try-with-resources

### Streams
- Contar vocales con streams
- Buscador de productos

### Principios SOLID
- `ImpresorInventario`, `ServicioVentas` y `TelegramNotificador`

### Pruebas
- `InventarioTest`: 5 pruebas con JUnit 5
- `ServicioVentasTest`: prueba con Mockito

## Cómo ejecutar las pruebas

Desde la carpeta del proyecto:

    mvn test

Debe terminar con `BUILD SUCCESS`.

## Autor

Jim Acosta - [GitHub](https://github.com/JimAcosta123)