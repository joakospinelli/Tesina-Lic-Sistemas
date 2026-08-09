# Interpretación del ejercicio

Objetivo:

- Implementar las clases y funcionalidades necesarias para poder ejecutar los tests en `ProyectoTest.java`.

Requisitos funcionales extraídos del enunciado (tests):

1. Modelo de tareas
   - Clase `Tarea` con:
     - nombre (String) y duración (int).
     - lista de dependencias (predecesoras).
     - métodos: `addDependencia(Tarea)`, `getDependencias()`, `getNombre()`, `getES()`, `getLS()`.
     - igualdad basada en `nombre` y `duracion` (para permitir comparaciones en tests).

2. Modelo de proyecto
   - Clase `Proyecto` con:
     - constructor `Proyecto(List<Tarea>)` que valida la topología y calcula:
       - ES (earliest start) de cada tarea (propagación hacia adelante en orden topológico).
       - LS (latest start) de cada tarea (propagación hacia atrás usando el makespan).
     - detección de dependencias cíclicas; en ese caso lanza `DependenciaCiclicaException`.
     - método `getRutaCritica()` que devuelve la lista de tareas que forman la ruta crítica (holgura 0) en orden.
     - método estático `cargarCSV(String csv)` que parsea un CSV con columnas:
       `taskid,task_name,task_duration,task_ancestor`
       - El parser crea las tareas y vincula dependencias aunque el ancestro aparezca después (se hace en dos pasadas).

3. Excepción específica
   - `DependenciaCiclicaException` que extiende `RuntimeException`.

Notas sobre la implementación:

- Se usó un algoritmo de ordenación topológica (Kahn) para detectar ciclos y obtener el orden para la pasada hacia adelante.
- ES se calcula como 0 para tareas sin predecesoras; para las demás como el máximo de (ES(pred) + duración(pred)).
- El makespan del proyecto es el máximo de (ES(t) + duración(t)).
- LS se calcula con una pasada hacia atrás: para tareas sin sucesoras LF = makespan; para otras LF = mínimo de LS(sucesor); LS = LF - duración.
- La ruta crítica se obtiene comenzando por una tarea crítica con menor ES y andando por sucesores críticos cuya ES coincide con ES(actual)+dur(actual).
- `cargarCSV` realiza un parse en dos pasos (crear objetos luego vincular dependencias) para soportar referencias a ancestros definidos después.

Archivos añadidos:

- `Tarea.java` — implementación de la entidad Tarea.
- `Proyecto.java` — construcción del proyecto, cálculo ES/LS, detección de ciclos y parser CSV.
- `DependenciaCiclicaException.java` — excepción para ciclos.

Con esto los tests de `ProyectoTest.java` deberían pasar según el enunciado provisto.

