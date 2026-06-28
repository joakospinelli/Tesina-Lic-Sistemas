import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee un archivo CSV con las columnas:
 * taskid, task_name, task_duration, task_ancestor
 *
 * El campo de ancestros puede contener varias predecesoras separadas por
 * ';', '|' o espacios. Si una tarea no tiene ancestros el campo queda vacio.
 */
public final class CsvReader {

    private CsvReader() {
    }

    public static List<Task> read(Path csvPath) throws IOException {
        List<Task> tasks = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            boolean headerSkipped = false;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }

                List<String> fields = splitCsvLine(line);

                // Detecta y omite la fila de encabezado (la primera fila si no es numerica).
                if (!headerSkipped && looksLikeHeader(fields)) {
                    headerSkipped = true;
                    continue;
                }
                headerSkipped = true;

                if (fields.size() < 3) {
                    throw new IOException("Linea " + lineNumber + " invalida (se esperaban al menos 3 columnas): " + line);
                }

                String id = fields.get(0).trim();
                String name = fields.get(1).trim();
                String durationText = fields.get(2).trim();
                String ancestorsText = fields.size() >= 4 ? fields.get(3).trim() : "";

                int duration;
                try {
                    duration = Integer.parseInt(durationText);
                } catch (NumberFormatException ex) {
                    throw new IOException("Linea " + lineNumber + ": la duracion '" + durationText
                            + "' no es un numero entero valido.");
                }

                tasks.add(new Task(id, name, duration, parseAncestors(ancestorsText)));
            }
        }

        if (tasks.isEmpty()) {
            throw new IOException("El archivo CSV no contiene tareas.");
        }
        return tasks;
    }

    private static boolean looksLikeHeader(List<String> fields) {
        if (fields.isEmpty()) {
            return false;
        }
        // Si la tercera columna (duracion) no es numerica, la fila es un encabezado.
        String first = fields.get(0).trim().toLowerCase();
        if (first.equals("taskid") || first.equals("task_id") || first.equals("id")) {
            return true;
        }
        if (fields.size() >= 3) {
            try {
                Integer.parseInt(fields.get(2).trim());
                return false;
            } catch (NumberFormatException ex) {
                return true;
            }
        }
        return false;
    }

    /** Separa los ancestros admitiendo ';', '|', ',' internas y espacios como separadores. */
    private static List<String> parseAncestors(String text) {
        List<String> result = new ArrayList<>();
        if (text == null || text.isBlank()) {
            return result;
        }
        // Normaliza palabras que representan "sin ancestro".
        String normalized = text.trim();
        if (normalized.equalsIgnoreCase("none") || normalized.equals("-") || normalized.equals("0")) {
            return result;
        }
        for (String part : normalized.split("[;|\\s]+")) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                result.add(trimmed);
            }
        }
        return result;
    }

    /** Parser CSV minimo que respeta campos entre comillas dobles. */
    private static List<String> splitCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(c);
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                } else if (c == ',') {
                    fields.add(current.toString());
                    current.setLength(0);
                } else {
                    current.append(c);
                }
            }
        }
        fields.add(current.toString());
        return fields;
    }
}
