# Enunciado del ejercicio

Se pide implementar las clases necesarias para que el test proporcionado compile y pase. El test crea distintos sandwiches mediante un patrón Builder y verifica el precio total de cada uno, además de comprobar que un `Director` construye sandwiches preconfigurados.

Requisitos implementados:
- Clases de dominio: `Pan`, `Aderezo`, `Principal`, `Adicional` (cada una con nombre y precio).
- Clase `Sandwich` que almacena los componentes y calcula el precio total con `getPrecio()`.
- `SandwichBuilder` que permite encadenar métodos `conPan`, `conAderezo`, `conPrincipal` y `conAdicional` y que extiende `Sandwich` para que la instancia resultante pueda asignarse directamente a `Sandwich` en el test.
- `Director` con el método `construirSandwich(SandwichType)` que devuelve sandwiches preconfigurados (`CLASICO`, `VEGETARIANO`, `VEGANO`, `SIN_TACC`).
- Enumeración `SandwichType` con los tipos usados en los tests.

Decisiones de diseño:
- `SandwichBuilder` extiende `Sandwich` para que las llamadas encadenadas terminen en una instancia que sea un `Sandwich` sin necesidad de llamar a un método `build()` explícito en el test.
- Los precios se suman ignorando componentes nulos, para permitir crear sandwiches parciales.

Archivos añadidos:
- `Sandwich.java`, `SandwichBuilder.java`, `Pan.java`, `Aderezo.java`, `Principal.java`, `Adicional.java`, `Director.java`, `SandwichType.java`

Con esto, los tests agrupados en `Test.java` deben pasar verificando los precios y la construcción por parte del `Director`.

