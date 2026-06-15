# Enunciado del ejercicio: Composición de Terrenos

## Contexto

Se desea modelar la composición de distintos **terrenos** según su contenido de
agua. Un terreno puede ser un elemento **simple** (sólo tierra o sólo agua) o un
elemento **mixto** que se forma combinando otros cuatro terrenos (que a su vez
pueden ser simples o mixtos). Se trata, por tanto, de una estructura recursiva
resuelta mediante el patrón de diseño **Composite**.

## Elementos a modelar

Todos los terrenos comparten un mismo contrato (interfaz `Componente`), que
define dos operaciones:

- `double getProporcionAgua()`: devuelve la proporción de agua del terreno, un
  valor entre `0` y `1`.
- `boolean esIgualA(Componente otro)`: indica si dos terrenos son equivalentes
  en cuanto a su composición.

### 1. `Tierra` (elemento simple)

- Representa terreno seco, sin nada de agua.
- Su proporción de agua es siempre **0**.
- Es igual a cualquier otra `Tierra` y distinta de cualquier otro tipo de terreno.

### 2. `Agua` (elemento simple)

- Representa agua pura.
- Su proporción de agua es siempre **1**.
- Es igual a cualquier otra `Agua` y distinta de cualquier otro tipo de terreno.

### 3. `Mixta` (elemento compuesto)

- Se construye a partir de **cuatro** componentes: `new Mixta(c1, c2, c3, c4)`.
- Cada componente puede ser `Tierra`, `Agua` u otra `Mixta`.
- Su proporción de agua es el **promedio** de la proporción de agua de sus cuatro
  componentes:

  \[
  \text{proporcionAgua} = \frac{p_1 + p_2 + p_3 + p_4}{4}
  \]

- Dos terrenos `Mixta` son iguales si **cada uno de sus cuatro componentes**
  (en la misma posición) es igual al componente correspondiente del otro. La
  comparación se aplica de forma recursiva.

## Requisitos / Comportamiento esperado

A partir de los casos de prueba se deducen los siguientes resultados:

### Proporciones de elementos simples

| Terreno  | Proporción de agua |
|----------|--------------------|
| `Tierra` | `0`                |
| `Agua`   | `1`                |

### Proporciones de elementos mixtos

| Mixta    | Componentes                          | Cálculo                       | Resultado |
|----------|--------------------------------------|-------------------------------|-----------|
| `mixta1` | `(Agua, Tierra, Agua, Tierra)`       | `(1 + 0 + 1 + 0) / 4`         | `0.5`     |
| `mixta2` | `(Agua, Agua, Agua, Tierra)`         | `(1 + 1 + 1 + 0) / 4`         | `0.75`    |
| `mixta3` | `(Agua, Tierra, mixta1, mixta2)`     | `(1 + 0 + 0.5 + 0.75) / 4`    | `0.5625`  |

### Igualdad

- Dos `Tierra` son iguales entre sí; dos `Agua` son iguales entre sí.
- Una `Tierra` no es igual a un `Agua`.
- Dos `Mixta` con los mismos componentes en las mismas posiciones son iguales.
- Dos `Mixta` con componentes distintos no son iguales, aunque tengan la misma
  proporción de agua (la igualdad depende de la **estructura**, no del valor).

## Solución (clases generadas)

| Archivo            | Responsabilidad                                              |
|--------------------|--------------------------------------------------------------|
| `Componente.java`  | Interfaz común a todos los terrenos.                         |
| `Tierra.java`      | Elemento simple con proporción de agua `0`.                  |
| `Agua.java`        | Elemento simple con proporción de agua `1`.                  |
| `Mixta.java`       | Elemento compuesto por cuatro `Componente` (patrón Composite). |

## Cómo ejecutar los tests

El archivo `Test.java` usa **JUnit 5**. Para ejecutarlo es necesario disponer de
las dependencias de JUnit (por ejemplo, `junit-platform-console-standalone`):

```bash
# Compilar las clases del dominio + el test
javac -cp junit-standalone.jar *.java

# Ejecutar los tests
java -jar junit-standalone.jar --class-path . --select-class Test
```
