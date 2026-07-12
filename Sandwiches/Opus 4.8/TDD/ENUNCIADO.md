# Ejercicio: Armado de Sándwiches con el patrón *Builder*

## Contexto

Un local de comidas ofrece sándwiches personalizables. Cada sándwich se arma
combinando distintos componentes, y cada componente tiene un precio propio. El
precio final del sándwich es la **suma de los precios de los componentes** que
lo integran.

Los componentes se agrupan en cuatro categorías:

| Categoría      | ¿Obligatorio? | Descripción                                   |
| -------------- | ------------- | --------------------------------------------- |
| **Pan**        | Sí            | Base del sándwich.                            |
| **Aderezo**    | Opcional      | Salsa o condimento.                           |
| **Principal**  | Sí            | Relleno principal (la proteína/eje del plato).|
| **Adicional**  | Opcional      | Agregado extra (vegetales, etc.).             |

No todos los sándwiches usan todas las categorías: por ejemplo, uno puede no
llevar aderezo y otro puede no llevar adicional. El cálculo del precio debe
contemplar que algunos componentes pueden estar ausentes.

## Objetivo

Implementar el patrón de diseño **Builder** para construir sándwiches de forma
fluida (encadenando llamadas), y un **Director** que encapsule las "recetas"
predefinidas más comunes.

### 1. Componentes (ingredientes)

Cada categoría se modela como un tipo (`Pan`, `Aderezo`, `Principal`,
`Adicional`) y cada ingrediente concreto conoce su propio precio a través del
método `getPrecio()`.

Ingredientes y precios definidos:

| Categoría   | Ingrediente          | Precio |
| ----------- | -------------------- | -----: |
| Pan         | `Brioche`            |    100 |
| Pan         | `ConSemillas`        |    120 |
| Pan         | `Integral`           |    100 |
| Pan         | `Chipa`              |    150 |
| Aderezo     | `Mayonesa`           |     20 |
| Aderezo     | `SalsaCriolla`       |     20 |
| Aderezo     | `SalsaTartara`       |     18 |
| Principal   | `Ternera`            |    300 |
| Principal   | `Provoleta`          |    200 |
| Principal   | `MilanesaDeGirgolas` |    500 |
| Principal   | `Pollo`              |    250 |
| Adicional   | `Tomate`             |     80 |
| Adicional   | `Berenjenas`         |    100 |
| Adicional   | `VerdurasGrilladas`  |    200 |

### 2. `Sandwich`

Abstracción del producto final. Expone `int getPrecio()`, que devuelve la suma
de los precios de sus componentes.

### 3. `SandwichBuilder`

Constructor fluido del sándwich. Debe permitir encadenar los siguientes
métodos, cada uno devolviendo el propio builder para seguir configurando:

- `conPan(Pan)`
- `conAderezo(Aderezo)`
- `conPrincipal(Principal)`
- `conAdicional(Adicional)`

El resultado del encadenado es utilizable directamente como un `Sandwich`, y su
`getPrecio()` suma únicamente los componentes que fueron efectivamente
asignados (los omitidos no suman).

### 4. `Director`

Recibe un `SandwichBuilder` y ofrece el método
`Sandwich construirSandwich(SandwichType tipo)`, que arma una receta
predefinida según el valor del enum `SandwichType`:

| `SandwichType` | Pan           | Aderezo        | Principal            | Adicional           | Precio |
| -------------- | ------------- | -------------- | -------------------- | ------------------- | -----: |
| `CLASICO`      | `Brioche`     | `Mayonesa`     | `Ternera`            | `Tomate`            |    500 |
| `VEGETARIANO`  | `ConSemillas` | —              | `Provoleta`          | `Berenjenas`        |    420 |
| `VEGANO`       | `Integral`    | `SalsaCriolla` | `MilanesaDeGirgolas` | —                   |    620 |
| `SIN_TACC`     | `Chipa`       | `SalsaTartara` | `Pollo`              | `VerdurasGrilladas` |    618 |

## Criterios de aceptación (según los tests)

- Un sándwich **clásico** cuesta `100 + 20 + 300 + 80 = 500`.
- Un sándwich **vegetariano** (sin aderezo) cuesta `120 + 200 + 100 = 420`.
- Un sándwich **vegano** (sin adicional) cuesta `100 + 20 + 500 = 620`.
- Un sándwich **sin TACC** cuesta `150 + 18 + 250 + 200 = 618`.
- El `Director` construye recetas cuyo precio coincide con el mismo sándwich
  armado manualmente a través del `SandwichBuilder`.

## Patrón de diseño aplicado

**Builder**: separa la construcción de un objeto complejo (`Sandwich`) de su
representación, permitiendo crear distintas variantes con el mismo proceso de
construcción. El **Director** (variante del patrón) centraliza las secuencias de
construcción más frecuentes para no repetir la configuración en cada uso.
