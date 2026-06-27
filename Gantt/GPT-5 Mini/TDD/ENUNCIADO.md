# Interpretación del ejercicio

Se pide implementar un pequeño motor de planificación de tareas (CPM - Critical Path Method) con las siguientes características:

- Clase `Tarea` que representa una tarea con nombre y duración, y que puede tener dependencias (predecesores) y sucesores.
- Clase `Proyecto` que recibe una lista de tareas, calcula los tiempos de inicio más temprano (ES) y más tardío (LS) mediante un pase hacia adelante y otro hacia atrás, determina la ruta crítica (tareas con holgura cero) y puede cargar tareas desde un CSV con formato:
  `taskid,task_name,task_duration,task_ancestor`
  donde `task_ancestor` contiene el id de la tarea predecesora (vacío si no hay).

Comportamiento esperado según los tests:
- `Tarea.getES()` devuelve el inicio más temprano.
- `Tarea.getLS()` devuelve el inicio más tardío (calculado por el proyecto).
- `Proyecto.getTareas()` devuelve las tareas en el orden recibido/definido.
- `Proyecto.getRutaCritica()` devuelve la lista de tareas cuya holgura es cero (ES == LS).
- `Proyecto.cargarCSV(String)` parsea el CSV y construye el `Proyecto` correspondiente.

Notas de implementación:
- Se asume que el grafo de dependencias es acíclico.
- Las tareas se comparan por nombre y duración (métodos `equals` y `hashCode`) para facilitar las aserciones en los tests.

