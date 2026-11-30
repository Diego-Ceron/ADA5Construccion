# Gestor de inventario

Este proyecto contiene funciones básicas para calcular precios, comprobar
existencias y generar códigos de lote.

## Cambios de esta versión

- Se corrige la validación de existencias para que un inventario exactamente
  igual a la cantidad solicitada se considere suficiente.
- Se añaden validaciones de los valores recibidos para casos que deberian de rechazarse
- Los números negativos de lote se normalizan a su valor absoluto, incluso para
  `Integer.MIN_VALUE`.
- Se agregan comentarios Javadoc a la clase y a sus métodos públicos.

## Pruebas y documentación

Ejecuta la suite con `mvn test`. Para regenerar la documentación HTML en `docs/`,
ejecuta desde la raíz del proyecto:

```text
javadoc -encoding UTF-8 -d docs src/main/java/GestorInventario.java
```
