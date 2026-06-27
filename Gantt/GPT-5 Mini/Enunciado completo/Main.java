import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Uso: java -cp src Main <ruta_csv>");
            System.exit(2);
        }
        Path csv = Paths.get(args[0]);
        GanttModel model = new GanttModel();
        try {
            model.loadFromCsv(csv);
            model.computeEarlyLate();
            printReport(model);
        } catch (Exception ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace(System.err);
            System.exit(1);
        }
    }

    private static void printReport(GanttModel model) {
        System.out.println("Tareas:");
        System.out.println("id\tname\tduration\tES\tEF\tLS\tLF\tslack\tcritical");
        for (Task t : model.topologicalSort()) {
            String crit = (t.slack() == 0) ? "YES" : "NO";
            System.out.printf("%s\t%s\t%d\t\t%d\t%d\t%d\t%d\t%d\t%s%n",
                    t.id, t.name, t.duration, t.es, t.ef, t.ls, t.lf, t.slack(), crit);
        }
        System.out.println();
        List<List<Task>> paths = model.criticalPaths();
        if (paths.isEmpty()) {
            System.out.println("No se encontraron caminos críticos.");
        } else {
            System.out.println("Caminos críticos encontrados: " + paths.size());
            int i = 1;
            for (List<Task> p : paths) {
                System.out.printf("Camino %d: ", i++);
                for (int j = 0; j < p.size(); j++) {
                    Task t = p.get(j);
                    System.out.print(t.id);
                    if (j < p.size() - 1) System.out.print(" -> ");
                }
                int totalDuration = p.stream().mapToInt(t -> t.duration).sum();
                System.out.printf(" (duración total = %d)%n", totalDuration);
            }
        }
    }
}

