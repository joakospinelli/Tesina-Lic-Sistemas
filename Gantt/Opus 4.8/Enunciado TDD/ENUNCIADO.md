# Planificación de Proyectos – Método del Camino Crítico (CPM)

## Enunciado

Se desea modelar la planificación de un proyecto compuesto por **tareas**. Cada
tarea tiene un **nombre**, una **duración** y puede **depender** de otras tareas
(sus predecesoras): una tarea no puede comenzar hasta que todas sus predecesoras
hayan finalizado.

A partir de este modelo se pide implementar el **Método del Camino Crítico
(CPM, *Critical Path Method*)**, que permite calcular los tiempos de comienzo de
cada tarea y determinar qué tareas son críticas para la duración total del
proyecto.

Se deben implementar dos clases:

### Clase `Tarea`

- Se construye con un nombre y una duración: `new Tarea("A", 3)`.
- Permite registrar dependencias con `addDependencia(Tarea predecesora)`.
- Expone:
  - `getES()` → **Early Start** (inicio más temprano).
  - `getLS()` → **Late Start** (inicio más tardío).
  - getters de nombre, duración y dependencias.
- Dos tareas se consideran **iguales** si tienen el mismo nombre y la misma
  duración (necesario para comparar listas de tareas en los tests).

### Clase `Proyecto`

- Se construye con la lista de tareas que lo componen:
  `new Proyecto(List.of(a, b, c))`.
- Al construirse, calcula automáticamente el ES y el LS de cada tarea.
- Expone:
  - `getTareas()` → la lista de tareas del proyecto.
  - `getRutaCritica()` → la lista de tareas críticas (sin holgura).
  - `cargarCSV(String csv)` (método estático) → construye un `Proyecto` a partir
    de un CSV.

## Definiciones del CPM

Sea una tarea con duración `d`, predecesoras (dependencias) y sucesoras.

**Pasada hacia adelante (cálculo del ES):**

- `ES = 0` si la tarea no tiene predecesoras.
- `ES = máximo( EF de cada predecesora )` en caso contrario.
- `EF` (Early Finish) `= ES + duración`.

Cuando una tarea tiene **varias predecesoras**, su inicio temprano es el mayor de
los fines tempranos de todas ellas (debe esperar a la más lenta).

**Pasada hacia atrás (cálculo del LS):**

- Duración del proyecto `= máximo( EF de todas las tareas )`.
- `LF` (Late Finish) `= duración del proyecto` si la tarea no tiene sucesoras.
- `LF = mínimo( LS de cada sucesora )` en caso contrario.
- `LS = LF − duración`.

**Ruta crítica:**

- Una tarea es **crítica** cuando no tiene holgura, es decir `ES == LS`.
- La **ruta crítica** es el conjunto de tareas críticas; cualquier retraso en
  ellas retrasa todo el proyecto.

## Formato CSV

El método `Proyecto.cargarCSV` recibe un texto con la cabecera y una fila por
tarea:

```
taskid,task_name,task_duration,task_ancestor
1,A,3,
2,B,2,1
3,C,6,2
```

- `taskid`: identificador de la tarea.
- `task_name`: nombre.
- `task_duration`: duración.
- `task_ancestor`: id de la tarea predecesora (vacío si no tiene). Se admiten
  varias predecesoras separadas por espacios.

## Casos de prueba

El ejercicio se valida con los siguientes proyectos.

### Proyecto 1: cadena lineal `A → B → C`

| Tarea | Duración | Depende de | ES | LS |
|-------|----------|------------|----|----|
| A     | 3        | —          | 0  | 0  |
| B     | 2        | A          | 3  | 3  |
| C     | 6        | B          | 5  | 5  |

Duración total: 11. Ruta crítica: `[A, B, C]` (toda la cadena es crítica).

### Proyecto 2: convergencia `D, E → F`

| Tarea | Duración | Depende de | ES | LS |
|-------|----------|------------|----|----|
| D     | 3        | —          | 0  | 1  |
| E     | 4        | —          | 0  | 0  |
| F     | 1        | D, E       | 4  | 4  |

Duración total: 5. La tarea `F` tiene dos predecesoras, por lo que su ES es el
máximo de los fines de `D` (3) y `E` (4) → 4. La tarea `D` tiene 1 unidad de
holgura (`ES=0`, `LS=1`), mientras que `E` y `F` son críticas.

Ruta crítica: `[E, F]`.

### Carga desde CSV

Cargar el CSV de ejemplo (cadena `A → B → C`) debe reconstruir el Proyecto 1,
con sus mismas tareas, ruta crítica y valores de ES/LS.

## Notas sobre el archivo de test original

El `Test.java` provisto no compilaba; para poder ejecutarlo se aplicaron las
siguientes correcciones (sin alterar la intención del ejercicio):

1. Se agregó `import java.util.List;`.
2. Las sentencias `addDependencia(...)` estaban escritas directamente en el
   cuerpo de la clase (algo no permitido en Java); se movieron a un bloque de
   inicialización de instancia `{ ... }`.
3. En `testRutaCritica` se usaba una variable inexistente `rutaCritica` y el
   proyecto `p1`; se corrigió para comparar contra la variable `criticas`
   obtenida de `p2`, que es la que produce la ruta esperada `[E, F]`.
4. La clase se renombró de `Test` a `ProyectoTest`, ya que tener una clase
   llamada `Test` en el mismo archivo que `import org.junit.jupiter.api.Test`
   genera un conflicto de nombres.

## Cómo ejecutar

Con JDK 17 y el jar de JUnit en `lib/`:

```powershell
# Compilar
javac -cp "lib\junit-platform-console-standalone-1.10.2.jar" -d out Tarea.java Proyecto.java ProyectoTest.java

# Ejecutar los tests
java -jar "lib\junit-platform-console-standalone-1.10.2.jar" execute -cp out --select-class ProyectoTest --details=tree
```
