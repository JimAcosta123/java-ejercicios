# Mis notas de Java

## Los 4 pilares de la POO

### 1. Encapsulamiento
Es proteger los datos de una clase para que nadie los cambie sin pasar por sus reglas.
En mi clase `Cuenta`, el `saldo` es `private`. Para cambiarlo hay que usar `depositar` o `retirar`.

### 2. Herencia
Es que una clase reciba todo lo de otra para no repetir código.
`CuentaAhorros` y `CuentaCorriente` heredan de `Cuenta`: reciben `depositar`, `retirar` y `getSaldo`.

### 3. Polimorfismo
Es que un mismo mensaje funcione distinto según el objeto que lo recibe.
`ServicioVentas` llama a `notificador.enviar(...)` sin saber si es `CorreoNotificador` o `SmsNotificador`. Cada uno envía a su manera, y puedo cambiar uno por otro sin tocar `ServicioVentas`.

### 4. Abstracción
Es definir qué se debe hacer y dejar el cómo a las clases hijas.
`Cuenta` declara `comisionMensual()` sin código, porque el cálculo depende del tipo de cuenta.


## Interfaz vs. clase abstracta

### Clase abstracta (Cuenta)
Qué es: una clase que sirve de base para otras y que no se puede crear directamente. No puedo hacer `new Cuenta()`, solo crear una `CuentaAhorros` o una `CuentaCorriente`.
Qué puede tener adentro: datos guardados (como el `saldo`), métodos con código (`depositar`, `retirar`) y métodos sin código (`comisionMensual`) que las hijas están obligadas a completar. Una clase solo puede heredar de una clase.

### Interfaz (Notificador)
Qué es: un contrato que dice qué debe saber hacer una clase, sin decir cómo. Tampoco se puede crear con `new Notificador()`.
Qué puede tener adentro: básicamente la lista de métodos (como `enviar`), sin datos propios ni lógica. Una clase puede implementar varias interfaces a la vez.

### Cuándo uso cada una
- Clase abstracta: cuando las clases son de la misma familia y comparten datos y código. Ejemplo: las cuentas, que todas tienen saldo y todas depositan y retiran.
- Interfaz: cuando las clases no se parecen entre sí, pero todas deben saber hacer lo mismo. Ejemplo: correo y SMS no comparten datos, solo comparten que ambos pueden enviar.


## Colecciones

### List
Guarda elementos en orden y permite repetidos. Se accede por posición (el primero, el segundo...).
Cuándo la uso: cuando importa el orden o puede haber elementos iguales, como una lista de productos.

### Set
Guarda elementos sin repetir. Si agrego uno que ya existe, lo ignora.
Cuándo lo uso: cuando necesito valores únicos, como una lista de correos sin duplicados.

### Map
Guarda pares de clave y valor. La clave no se repite, y con ella encuentro el valor rápido.
Mi `Inventario` usa un `Map` de producto a cantidad: la clave es el nombre ("arroz") y el valor es el stock (10).
Cuándo lo uso: cuando quiero buscar algo por un nombre o un código.

### Comparator
Es una regla para ordenar objetos. Me deja decidir por qué campo ordenar, como por precio o por nombre.


## Excepciones

### Qué es una excepción
Es un error que pasa mientras el programa corre. Si no la manejo, el programa se detiene.

### throw y catch
- `throw`: lanzo la excepción cuando detecto un problema. En mi `Cuenta`, si el monto no es positivo hago `throw new IllegalArgumentException("El monto debe ser positivo")`.
- `try/catch`: pruebo un bloque de código y, si lanza una excepción, la atrapo en el `catch` y decido qué hacer sin que el programa se caiga.

### Checked y unchecked
- Checked: Java me obliga a manejarlas o declararlas (por ejemplo, un error al leer un archivo).
- Unchecked: Java no me obliga (por ejemplo, `IllegalArgumentException`). Mi `StockInsuficienteException` es de este tipo: la lanzo cuando intento vender más de lo que hay y mis pruebas la verifican con `assertThrows`.

### Excepción propia
Creé `StockInsuficienteException` para que el error diga exactamente qué pasó (falta stock), en vez de usar una excepción genérica.

### try-with-resources
En `LeerArchivo` abro `datos.txt` dentro del paréntesis del `try`. Java cierra el archivo solo al terminar, aunque haya un error. Así no se me olvida cerrarlo.

### Regla que me llevo
Nunca dejo un `catch` vacío: siempre muestro o registro el error, porque si no el problema queda escondido.


## Streams

### Qué es un stream
Es una forma de procesar una colección paso a paso, como una cadena de montaje: los datos entran, pasan por varias operaciones y al final sale un resultado. No modifica la lista original.

### Las tres partes
1. Origen: de dónde salen los datos. Ejemplo: `lista.stream()`.
2. Operaciones intermedias: transforman los datos. Las más comunes son:
   - `filter`: se queda solo con los que cumplen una condición.
   - `map`: transforma cada elemento en otra cosa.
   - `sorted`: los ordena.
3. Operación final: produce el resultado. Ejemplos: `collect` (arma una lista), `count` (cuenta), `findFirst` (el primero).

### Ejemplo
Nombres de más de 3 letras, en mayúsculas:

    List<String> resultado = nombres.stream()
            .filter(n -> n.length() > 3)
            .map(String::toUpperCase)
            .collect(Collectors.toList());

### Qué es `->`
Es una lambda: una función corta escrita en el mismo lugar donde se usa. `n -> n.length() > 3` significa "dado un n, devuelve si su largo es mayor que 3".

### Optional
Es una caja que puede tener un valor o estar vacía. Se usa cuando una búsqueda puede no encontrar nada, para evitar errores con `null`.

### Cuándo uso streams
Cuando quiero filtrar, transformar o buscar en una colección y el código queda más corto y claro que con un `for`.


## SOLID

Son 5 reglas para escribir código ordenado y fácil de cambiar.

### S: una clase, una responsabilidad
Cada clase hace una sola cosa. `ImpresorInventario` solo se encarga de imprimir, y `Inventario` solo de guardar y descontar stock.

### O: abierto para agregar, cerrado para modificar
Puedo agregar funciones nuevas sin reescribir lo que ya funciona. Con `Notificador`, agregar `TelegramNotificador` no obligó a tocar `ServicioVentas`.

### L: las hijas deben poder reemplazar a la madre
Si una clase usa una `Cuenta`, debe funcionar igual con `CuentaAhorros` o `CuentaCorriente`, sin sorpresas. Una hija no debe romper lo que la madre prometía. (Solo la he visto en teoría.)

### I: interfaces pequeñas
Mejor varias interfaces cortas que una gigante. Una clase no debe verse obligada a implementar métodos que no usa. (Solo la he visto en teoría.)

### D: depender de contratos, no de clases concretas
`ServicioVentas` recibe un `Notificador` (la interfaz) en su constructor, no un `CorreoNotificador` específico. Así puedo cambiarlo, y también poner un doble falso en las pruebas.

## Pruebas

### JUnit 5
Ejecuta mis pruebas automáticamente. Cada prueba es un método con `@Test`. Las pruebas van en `src/test/java`, no en `src/main`.

### Patrón Arrange-Act-Assert
1. Arrange: preparo los objetos y los datos.
2. Act: ejecuto lo que quiero probar.
3. Assert: verifico que el resultado sea el esperado.

### Verificaciones que he usado
- `assertEquals(esperado, real)`: compara dos valores.
- `assertThrows(Excepcion.class, () -> ...)`: verifica que se lance esa excepción.

### Mockito
Crea dobles falsos de las dependencias para probar una clase sola.
- `mock(Clase.class)`: