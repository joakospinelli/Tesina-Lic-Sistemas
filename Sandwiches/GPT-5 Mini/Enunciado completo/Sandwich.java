package src;

import java.util.ArrayList;
import java.util.List;

public class Sandwich {
    private final String name;
    private final List<Component> components = new ArrayList<>();

    public Sandwich(String name) {
        this.name = name;
    }

    public Sandwich add(Component c) {
        components.add(c);
        return this;
    }

    public int getPrice() {
        int sum = 0;
        for (Component c : components) {
            sum += c.getPrice();
        }
        return sum;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName()).append(":\n");
        for (Component c : components) {
            sb.append(" - ").append(c.toString()).append("\n");
        }
        sb.append("Total: ").append(getPrice()).append(" pesos\n");
        return sb.toString();
    }
}
