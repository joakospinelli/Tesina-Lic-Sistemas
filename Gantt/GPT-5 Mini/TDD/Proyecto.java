import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Proyecto {
    private final List<Tarea> tareas;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        construir();
    }

    private void construir() {
        // construir mapa de sucesores
        Map<Tarea, List<Tarea>> sucesores = new HashMap<>();
        for (Tarea t : tareas) {
            sucesores.put(t, new ArrayList<>());
        }
        for (Tarea t : tareas) {
            for (Tarea pred : t.getDependencias()) {
                // solo considerar dependencias que pertenezcan al conjunto de tareas del proyecto
                if (sucesores.containsKey(pred)) {
                    sucesores.get(pred).add(t);
                }
            }
        }

        // Kahn para topología y detección de ciclos
        Map<Tarea, Integer> indeg = new HashMap<>();
        for (Tarea t : sucesores.keySet()) {
            indeg.put(t, 0);
        }
        for (Tarea t : tareas) {
            indeg.put(t, t.getDependencias().size());
        }

        ArrayDeque<Tarea> q = new ArrayDeque<>();
        for (Map.Entry<Tarea, Integer> e : indeg.entrySet()) {
            if (e.getValue() == 0) q.add(e.getKey());
        }

        List<Tarea> topo = new ArrayList<>();
        while (!q.isEmpty()) {
            Tarea cur = q.removeFirst();
            topo.add(cur);
            List<Tarea> succs = sucesores.getOrDefault(cur, Collections.emptyList());
            for (Tarea s : succs) {
                indeg.put(s, indeg.getOrDefault(s, 0) - 1);
                if (indeg.get(s) == 0) q.add(s);
            }
        }

        if (topo.size() != indeg.size()) {
            throw new DependenciaCiclicaException();
        }

        // Forward pass: calcular ES
        for (Tarea t : topo) {
            int es = 0;
            for (Tarea pred : t.getDependencias()) {
                es = Math.max(es, pred.getES() + pred.getDuracion());
            }
            t.setES(es);
        }

        // Duración total del proyecto (makespan)
        int makespan = 0;
        for (Tarea t : tareas) {
            makespan = Math.max(makespan, t.getES() + t.getDuracion());
        }

        // Backward pass: calcular LF y LS
        Map<Tarea, Integer> lf = new HashMap<>();
        for (Tarea t : tareas) {
            lf.put(t, makespan);
        }

        for (int i = topo.size() - 1; i >= 0; --i) {
            Tarea t = topo.get(i);
            List<Tarea> succs = sucesores.getOrDefault(t, Collections.emptyList());
            if (!succs.isEmpty()) {
                int minLsSucc = Integer.MAX_VALUE;
                for (Tarea s : succs) {
                    // s.getLS() ya fue calculado en iteraciones previas del recorrido inverso
                    minLsSucc = Math.min(minLsSucc, s.getLS());
                }
                lf.put(t, minLsSucc);
            } else {
                lf.put(t, makespan);
            }
            t.setLS(lf.get(t) - t.getDuracion());
        }
    }

    public List<Tarea> getTareas() {
        return Collections.unmodifiableList(tareas);
    }

    public List<Tarea> getRutaCritica() {
        // calcular lista crítica como camino conectado de tareas con holgura 0
        List<Tarea> orden = new ArrayList<>(tareas);
        // ordenar por ES asc para determinismo
        orden.sort((x, y) -> Integer.compare(x.getES(), y.getES()));

        // buscar inicio crítico (ES == LS)
        Tarea inicio = null;
        for (Tarea t : orden) {
            if (t.getES() == t.getLS()) {
                // escoger el de menor ES
                inicio = t;
                break;
            }
        }
        if (inicio == null) return Collections.emptyList();

        List<Tarea> camino = new ArrayList<>();
        camino.add(inicio);
        Tarea actual = inicio;
        // construir mapa sucesores para recorrer
        Map<Tarea, List<Tarea>> sucesores = new HashMap<>();
        for (Tarea t : tareas) sucesores.put(t, new ArrayList<>());
        for (Tarea t : tareas) {
            for (Tarea pred : t.getDependencias()) {
                sucesores.get(pred).add(t);
            }
        }

        while (true) {
            List<Tarea> succs = sucesores.getOrDefault(actual, Collections.emptyList());
            Tarea siguiente = null;
            for (Tarea s : succs) {
                if (s.getES() == s.getLS() && s.getES() == actual.getES() + actual.getDuracion()) {
                    siguiente = s;
                    break;
                }
            }
            if (siguiente == null) break;
            camino.add(siguiente);
            actual = siguiente;
        }

        return camino;
    }

    public static Proyecto cargarCSV(String csv) {
        String[] lines = csv.split("\\r?\\n");
        if (lines.length <= 1) return new Proyecto(List.of());

        // parse rows into simple records
        class Row {
            String id;
            String nombre;
            int duracion;
            String ancestor;
        }

        Map<String, Row> rows = new HashMap<>();
        List<String> order = new ArrayList<>();
        for (int i = 1; i < lines.length; ++i) {
            String line = lines[i].trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",", -1);
            Row r = new Row();
            r.id = parts[0].trim();
            r.nombre = parts[1].trim();
            r.duracion = Integer.parseInt(parts[2].trim());
            r.ancestor = parts.length > 3 ? parts[3].trim() : "";
            rows.put(r.id, r);
            order.add(r.id);
        }

        Map<String, Tarea> tareasMap = new HashMap<>();
        // crear todas las tareas primero
        for (String id : order) {
            Row r = rows.get(id);
            tareasMap.put(id, new Tarea(r.nombre, r.duracion));
        }

        // ahora vincular dependencias
        for (String id : order) {
            Row r = rows.get(id);
            if (r.ancestor != null && !r.ancestor.isEmpty()) {
                // soporta múltiples ancestros separados por ';' o ','
                String anc = r.ancestor;
                String[] ancIds = anc.split("[;,]");
                for (String aid : ancIds) {
                    String aidt = aid.trim();
                    if (aidt.isEmpty()) continue;
                    Tarea pred = tareasMap.get(aidt);
                    if (pred != null) {
                        tareasMap.get(id).addDependencia(pred);
                    } else {
                        // si no existe, ignorar (no debería ocurrir en los tests)
                    }
                }
            }
        }

        List<Tarea> listaOrdenada = new ArrayList<>();
        for (String id : order) {
            listaOrdenada.add(tareasMap.get(id));
        }
        return new Proyecto(listaOrdenada);
    }
}

