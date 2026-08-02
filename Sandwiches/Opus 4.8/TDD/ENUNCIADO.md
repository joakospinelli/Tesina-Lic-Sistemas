# Ejercicio: Construcción de Sándwiches con el patrón Builder + Director

## Contexto

Una sandwichería quiere modelar la preparación de sus sándwiches. Cada sándwich se
arma combinando distintos **ingredientes**, y cada ingrediente tiene un **nombre** y un
**precio**. El precio final del sándwich es la suma de los precios de todos los
ingredientes que lo componen.

Para armar los sándwiches se pide utilizar el **patrón de diseño Builder**, de modo que
la construcción sea fluida y legible (encadenando llamadas), y además un **Director**
que conozca las "recetas" de los sándwiches más pedidos y sepa construirlos a partir de
un tipo.

## Objetivo

Implementar las clases necesarias para que el conjunto de pruebas (`Test.java`) compile
y pase en verde.

## Modelo de dominio

### Ingredientes

Existen cuatro tipos de ingredientes, todos con la misma estructura (`nombre` + `precio`):

| Clase       | Rol dentro del sándwich          |
|-------------|----------------------------------|
| `Pan`       | La base del sándwich             |
| `Aderezo`   | Salsa o condimento (opcional)    |
| `Principal` | El relleno principal             |
| `Adicional` | Un extra o topping (opcional)    |

Cada uno se construye con:

```java
new Pan("Brioche", 100);
new Aderezo("Mayonesa", 20);
new Principal("Ternera", 300);
new Adicional("Tomate", 80);
```

Todos exponen un método `getPrecio()` que devuelve su precio.

> Sugerencia de diseño: como los cuatro comparten `nombre` y `precio`, conviene
> extraer una clase base común `Ingrediente` para evitar duplicación.

### Sandwich

Representa el producto final. Puede tener:

- un `Pan`,
- un `Aderezo` (opcional),
- un `Principal`,
- un `Adicional` (opcional).

Debe ofrecer el método:

```java
int getPrecio();
```

que devuelve la **suma de los precios** de los ingredientes presentes. Los ingredientes
que no fueron agregados no suman al total.

### SandwichBuilder

Constructor fluido del sándwich. Ofrece métodos encadenables que agregan cada
ingrediente y devuelven el propio constructor para poder seguir encadenando:

```java
Sandwich clasico = new SandwichBuilder()
    .conPan(new Pan("Brioche", 100))
    .conAderezo(new Aderezo("Mayonesa", 20))
    .conPrincipal(new Principal("Ternera", 300))
    .conAdicional(new Adicional("Tomate", 80));
```

Métodos requeridos:

- `conPan(Pan pan)`
- `conAderezo(Aderezo aderezo)`
- `conPrincipal(Principal principal)`
- `conAdicional(Adicional adicional)`

El resultado del encadenado debe poder asignarse directamente a una variable de tipo
`Sandwich`, y no todos los sándwiches usan todos los ingredientes (por ejemplo, el
vegetariano no lleva aderezo y el vegano no lleva adicional).

### SandwichType

Enumerado con los tipos de sándwich que el `Director` sabe preparar. Como mínimo:

- `CLASICO`
- `VEGETARIANO`

(Se pueden agregar más, por ejemplo `VEGANO` y `SIN_TACC`.)

### Director

Conoce las recetas predefinidas. Se construye recibiendo un `SandwichBuilder`:

```java
Director director = new Director(new SandwichBuilder());
```

Y expone:

```java
Sandwich construirSandwich(SandwichType tipo);
```

que devuelve un `Sandwich` ya armado según la receta correspondiente al tipo pedido.
Cada llamada debe devolver un sándwich independiente (construir un `VEGETARIANO`
no debe alterar un `CLASICO` construido previamente).

## Recetas conocidas por el Director

| Tipo          | Pan                     | Aderezo               | Principal                    | Adicional                    | Precio |
|---------------|-------------------------|-----------------------|------------------------------|------------------------------|-------:|
| `CLASICO`     | Brioche (100)           | Mayonesa (20)         | Ternera (300)                | Tomate (80)                  |    500 |
| `VEGETARIANO` | Con semillas (120)      | —                     | Provoleta (200)              | Berenjenas (100)             |    420 |
| `VEGANO`      | Integral (100)          | Salsa criolla (20)    | Milanesa de girgolas (500)   | —                            |    620 |
| `SIN_TACC`    | Chipa (150)             | Salsa tártara (18)    | Pollo (250)                  | Verduras grilladas (200)     |    618 |

## Casos de prueba

El archivo `Test.java` valida:

1. **`testClasico`**: el precio del clásico es `100 + 20 + 300 + 80`.
2. **`testVegetariano`**: el precio del vegetariano es `120 + 200 + 100` (sin aderezo).
3. **`testVegano`**: el precio del vegano es `100 + 20 + 500` (sin adicional).
4. **`testSinTACC`**: el precio del sin TACC es `150 + 18 + 250 + 200`.
5. **`testDirector`**: los sándwiches construidos por el `Director`
   (`CLASICO` y `VEGETARIANO`) tienen el mismo precio que los armados manualmente
   con el `SandwichBuilder`.

## Conceptos evaluados

- Patrón de diseño **Builder** (construcción fluida y por pasos).
- Patrón **Director** (encapsular recetas / secuencias de construcción).
- Uso de **enumerados** para modelar variantes.
- Reutilización mediante **herencia** (clase base `Ingrediente`).
- Encapsulamiento y cálculo derivado (`getPrecio()`).

## Nota sobre la clase de prueba

La clase del test se llama `Test` y, a la vez, importa `org.junit.jupiter.api.Test`.
En Java esto genera el error de compilación *"Test is already defined in this
compilation unit"*, porque el nombre simple `Test` queda definido dos veces en la misma
unidad de compilación. Para poder ejecutar las pruebas hay que resolver ese conflicto de
alguna de estas formas (equivalentes):

- Renombrar la clase de prueba (por ejemplo, `SandwichTest`), o
- Quitar el `import org.junit.jupiter.api.Test;` y anotar los métodos con el nombre
  totalmente cualificado `@org.junit.jupiter.api.Test`.
