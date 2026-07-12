# Enunciado e interpretación del ejercicio

Crear las clases necesarias para que el archivo `Test.java` compile y pase los tests. El objetivo es implementar un sencillo patrón Builder para construir instancias de `Sandwich` y las clases de ingredientes con sus precios.

Requisitos implementados:
- Interfaz `Ingrediente` con método `getPrecio()`.
- Clase `Sandwich` que acumula componentes (pan, aderezo, principal, adicional) y calcula el precio total con `getPrecio()`.
- `SandwichBuilder` que extiende `Sandwich` y provee los métodos encadenables:
  - `conPan(...)`
  - `conAderezo(...)`
  - `conPrincipal(...)`
  - `conAdicional(...)`
- `Director` con `construirSandwich(SandwichType)` que crea combinaciones predefinidas para los tipos: `CLASICO`, `VEGETARIANO`, `VEGANO`, `SIN_TACC`.
- Todas las clases de ingredientes usadas en los tests (por ejemplo `Brioche`, `Mayonesa`, `Ternera`, `Tomate`, etc.) con el precio esperado por las aserciones del test.
