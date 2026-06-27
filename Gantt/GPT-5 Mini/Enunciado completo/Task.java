import java.util.ArrayList;
import java.util.List;

public class Task {
    public final String id;
    public final String name;
    public final int duration;

    public final List<Task> predecessors = new ArrayList<>();
    public final List<Task> successors = new ArrayList<>();

    // Scheduling fields (in time units same as duration)
    public int es = 0; // earliest start
    public int ef = 0; // earliest finish
    public int ls = Integer.MAX_VALUE; // latest start
    public int lf = Integer.MAX_VALUE; // latest finish

    public Task(String id, String name, int duration) {
        this.id = id;
        this.name = name;
        this.duration = duration;
    }

    public int slack() {
        if (ls==Integer.MAX_VALUE || es==Integer.MAX_VALUE) return Integer.MAX_VALUE;
        return ls - es;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", id, name);
    }
}

