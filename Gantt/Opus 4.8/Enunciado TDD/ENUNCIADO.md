# Ejercicio: Planificación de proyectos con el Método de la Ruta Crítica (CPM)

## Contexto

Se desea modelar la planificación de un proyecto compuesto por **tareas**
relacionadas mediante **dependencias**. Sobre ese modelo hay que aplicar el
**Método de la Ruta Crítica** (*Critical Path Method*, CPM) para determinar
en qué momento puede empezar cada tarea y cuáles de ellas forman la ruta
crítica del proyecto (aquellas que, si se retrasan, retrasan todo el proyecto).

El enunciado se deduce a partir del archivo de pruebas `ProyectoTest.java`, que
define el comportamiento esperado de las clases a implementar.

## Conceptos

Cada tarea tiene una **duración** y un conjunto de **predecesoras**
(dependencias): tareas que deben terminar antes de que ella pueda comenzar.

- **ES (Early Start / inicio más temprano):** momento más temprano en que una
  tarea puede comenzar.
  - Si no tiene predecesoras: `ES = 0`.
  - En caso contrario: `ES(t) = máx( ES(p) + duración(p) )` para toda
    predecesora `p`.
- **Duración total del proyecto:** el máximo de `ES(t) + duración(t)` entre
  todas las tareas.
- **LS (Late Start / inicio más tardío):** momento más tardío en que la tarea
  puede comenzar sin retrasar el proyecto.
  - `LF(t)` (fin más tardío) `= mín( LS(s) )` para toda sucesora `s`; si la
    tarea no tiene sucesoras, `LF(t) =` duración total del proyecto.
  - `LS(t) = LF(t) - duración(t)`.
- **Holgura:** `LS - ES`. Una tarea con holgura `0` es **crítica**.
- **Ruta crítica:** la secuencia de tareas con holgura `0`, ordenadas por su
  ES. Determina la duración mínima del proyecto.

## Clases a implementar

### `Tarea`

Representa una actividad del proyecto.

- Constructor: `Tarea(String nombre, int duracion)`.
- `void addDependencia(Tarea predecesora)`: agrega una tarea predecesora.
- `List<Tarea> getDependencias()`: devuelve sus predecesoras.
- `String getNombre()`, `int getDuracion()`.
- `int getES()`, `int getLS()`: valores calculados por el proyecto.
- Igualdad: dos tareas son iguales si comparten **nombre y duración** (esto
  permite comparar tareas cargadas desde CSV contra tareas creadas a mano).

### `Proyecto`

Representa un conjunto de tareas y ejecuta el algoritmo CPM.

- Constructor: `Proyecto(List<Tarea> tareas)`. Al construirse debe:
  1. Validar que el grafo de dependencias **no tenga ciclos**; si lo tiene,
     lanzar `DependenciaCiclicaException`.
  2. Calcular el `ES` de cada tarea (pasada hacia adelante).
  3. Calcular el `LS` de cada tarea (pasada hacia atrás).
- `List<Tarea> getTareas()`: las tareas del proyecto, en orden de inserción.
- `List<Tarea> getRutaCritica()`: las tareas críticas (holgura 0) ordenadas
  por ES.
- `static Proyecto cargarCSV(String csv)`: construye un proyecto desde un CSV.

### `DependenciaCiclicaException`

Excepción (no comprobada) que se lanza cuando el grafo de dependencias
contiene un ciclo y, por lo tanto, no admite un orden de ejecución válido.

## Formato CSV

El método `Proyecto.cargarCSV` recibe un texto con la siguiente estructura:

```
taskid,task_name,task_duration,task_ancestor
1,A,3,
2,B,2,1
3,C,6,2
```

- Columnas: identificador de la tarea, nombre, duración y ancestro
  (predecesora). La columna `task_ancestor` puede estar vacía.
- El orden de las tareas resultante respeta el orden de aparición por `taskid`.

**Requisito del proxy de predecesora:** una fila puede referenciar como
ancestro a una tarea que todavía no fue leída (aparece más abajo en el CSV).
En ese caso el parser debe crear un *proxy* (una tarea temporal) para ese
ancestro y, al procesar la fila real de esa tarea, **resolver** el proxy
completando su nombre y duración —manteniendo la misma referencia, de modo que
la dependencia ya registrada apunte a la tarea real.

## Ejemplos derivados de los tests

### Grafo base

```
a(3) -> b(2) -> c(6)
d(3) \
       -> f(1)
e(4) /
```

- `ES(a)=0`, `ES(b)=3`, `ES(c)=5`.
- `f` tiene dos predecesoras: `ES(f) = máx(0+3, 0+4) = 4`.
- Para el proyecto `p2 = {d, e, f}`: `LS(e)=0`, `LS(d)=1`, `LS(f)=4`.

### Topología compleja con *join* en G

Se unen ambas ramas en una tarea final `g(2)` que depende de `c` y de `f`:

```
a(3) -> b(2) -> c(6) \
                       -> g(2)
d(3) \                /
       -> f(1) ------/
e(4) /
```

- `ES(g) = máx(ES(c)+6, ES(f)+1) = máx(11, 5) = 11`.
- Duración total `= 11 + 2 = 13`.
- Ruta crítica: `a -> b -> c -> g` (holgura 0).
- La rama `d/e/f` **no** es crítica: tiene holgura (`LS(f) > ES(f)`).

### Dependencia cíclica

Si a las tareas `a -> b -> c` se les agrega `a` dependiendo de `c`, se cierra
el ciclo `a -> b -> c -> a`. Construir el `Proyecto` debe lanzar
`DependenciaCiclicaException`.

## Cómo ejecutar los tests

El proyecto usa **JUnit 5** y está en el paquete por defecto. Con JDK 21 y el
jar *junit-platform-console-standalone*:

```powershell
# Descargar JUnit (una sola vez)
Invoke-WebRequest `
  -Uri "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.3/junit-platform-console-standalone-1.11.3.jar" `
  -OutFile junit.jar

# Compilar
javac -cp junit.jar -d out Tarea.java DependenciaCiclicaException.java Proyecto.java ProyectoTest.java

# Ejecutar
java -jar junit.jar execute -cp out --scan-classpath
```

Resultado esperado: **8 tests, 8 correctos, 0 fallidos**.
