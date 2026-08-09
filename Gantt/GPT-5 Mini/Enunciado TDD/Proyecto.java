import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Proyecto {
    private final List<Tarea> tareas;
    private final Map<Tarea, List<Tarea>> sucesores = new HashMap<>();
    private final List<Tarea> ordenTopologico = new ArrayList<>();
    private int makespan = 0;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        construirSucesores();
        calcularESyDetectarCiclos();
        calcularLS();
    }

    private void construirSucesores() {
        for (Tarea t : tareas) {
            sucesores.putIfAbsent(t, new ArrayList<>());
        }
        for (Tarea t : tareas) {
            for (Tarea pred : t.getDependencias()) {
                sucesores.putIfAbsent(pred, new ArrayList<>());
                sucesores.get(pred).add(t);
            }
        }
    }

    private void calcularESyDetectarCiclos() {
        Map<Tarea, Integer> indeg = new HashMap<>();
        for (Tarea t : tareas) {
            indeg.put(t, t.getDependencias().size());
        }

        Queue<Tarea> q = new ArrayDeque<>();
        for (Map.Entry<Tarea, Integer> e : indeg.entrySet()) {
            if (e.getValue() == 0) {
                q.add(e.getKey());
                e.getKey().setES(0);
            }
        }

        ordenTopologico.clear();
        while (!q.isEmpty()) {
            Tarea cur = q.poll();
            ordenTopologico.add(cur);
            // actualizar makespan provisional
            makespan = Math.max(makespan, cur.getES() + cur.getDuracion());

            List<Tarea> succ = sucesores.getOrDefault(cur, Collections.emptyList());
            for (Tarea s : succ) {
                // actualizar ES del sucesor basándose en este predecesor
                int posibleES = cur.getES() + cur.getDuracion();
                if (posibleES > s.getES()) {
                    s.setES(posibleES);
                }
                indeg.put(s, indeg.get(s) - 1);
                if (indeg.get(s) == 0) {
                    q.add(s);
                }
            }
        }

        if (ordenTopologico.size() != tareas.size()) {
            throw new DependenciaCiclicaException("Se detectó un ciclo en las dependencias");
        }

        // recalcular makespan por si hay tareas finales con ES actualizado por varios preds
        makespan = 0;
        for (Tarea t : tareas) {
            makespan = Math.max(makespan, t.getES() + t.getDuracion());
        }
    }

    private void calcularLS() {
        // inicializar LS a makespan - dur para tareas sin sucesores; usamos el orden topológico inverso
        Map<Tarea, Integer> lf = new HashMap<>();
        for (Tarea t : tareas) {
            lf.put(t, Integer.MAX_VALUE);
        }

        // tareas sin sucesores: LF = makespan
        for (Tarea t : tareas) {
            List<Tarea> succ = sucesores.getOrDefault(t, Collections.emptyList());
            if (succ.isEmpty()) {
                lf.put(t, makespan);
            }
        }

        // procesar en orden topológico inverso
        for (int i = ordenTopologico.size() - 1; i >= 0; i--) {
            Tarea t = ordenTopologico.get(i);
            List<Tarea> succ = sucesores.getOrDefault(t, Collections.emptyList());
            int tareaLF;
            if (succ.isEmpty()) {
                tareaLF = lf.get(t); // ya debe ser makespan
            } else {
                int min = Integer.MAX_VALUE;
                for (Tarea s : succ) {
                    min = Math.min(min, lf.getOrDefault(s, Integer.MAX_VALUE));
                }
                tareaLF = min;
            }
            if (tareaLF == Integer.MAX_VALUE) {
                tareaLF = makespan;
            }
            lf.put(t, tareaLF);
            t.setLS(tareaLF - t.getDuracion());
        }
    }

    public List<Tarea> getRutaCritica() {
        // tareas con slack 0: LS == ES
        Set<Tarea> criticas = new HashSet<>();
        for (Tarea t : tareas) {
            if (t.getES() == t.getLS()) criticas.add(t);
        }

        if (criticas.isEmpty()) return Collections.emptyList();

        // encontrar la tarea crítica con menor ES como inicio
        Tarea inicio = null;
        for (Tarea t : criticas) {
            if (inicio == null || t.getES() < inicio.getES()) inicio = t;
        }

        List<Tarea> ruta = new ArrayList<>();
        Tarea actual = inicio;
        ruta.add(actual);
        while (true) {
            List<Tarea> succ = sucesores.getOrDefault(actual, Collections.emptyList());
            Tarea siguiente = null;
            for (Tarea s : succ) {
                if (criticas.contains(s) && s.getES() == actual.getES() + actual.getDuracion()) {
                    // elegir el sucesor crítico cuya ES coincide con la transición
                    siguiente = s;
                    break;
                }
            }
            if (siguiente == null) break;
            ruta.add(siguiente);
            actual = siguiente;
        }
        return ruta;
    }

    public static List<Tarea> cargarCSV(String csv) {
        String[] lines = csv.split("\\r?\\n");
        Map<String, Tarea> byId = new HashMap<>();
        Map<String, List<String>> ancestros = new HashMap<>();

        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty()) continue;
            // ignorar header si aparece
            if (line.toLowerCase().startsWith("taskid") || line.toLowerCase().startsWith("id,")) continue;
            String[] parts = line.split(",", -1);
            if (parts.length < 4) continue;
            String id = parts[0].trim();
            String name = parts[1].trim();
            String durStr = parts[2].trim();
            String anc = parts[3].trim();
            int dur = 0;
            try {
                dur = Integer.parseInt(durStr);
            } catch (NumberFormatException e) {
                dur = 0;
            }
            Tarea t = new Tarea(name, dur);
            byId.put(id, t);
            List<String> lista = new ArrayList<>();
            if (!anc.isEmpty()) {
                String[] tokens = anc.split("[;|]");
                for (String tok : tokens) {
                    String a = tok.trim();
                    if (!a.isEmpty()) lista.add(a);
                }
            }
            ancestros.put(id, lista);
        }

        // segunda pasada: vincular dependencias
        for (Map.Entry<String, List<String>> e : ancestros.entrySet()) {
            Tarea t = byId.get(e.getKey());
            if (t == null) continue;
            for (String pid : e.getValue()) {
                Tarea pred = byId.get(pid);
                if (pred != null) {
                    t.addDependencia(pred);
                }
            }
        }

        return new ArrayList<>(byId.values());
    }
}

