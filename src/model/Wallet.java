package model;

import java.util.EnumMap;
import java.util.Map;

// Keeps the total deposit and how much was spent in each category.
public class Wallet {

    private long deposit;
    private final Map<Category, Long> costs = new EnumMap<>(Category.class);

    public void addDeposit(long amount) {
        deposit += amount;
    }

    public void addCost(Category category, long amount) {
        costs.merge(category, amount, Long::sum);
    }

    public long deposit() {
        return deposit;
    }

    public long cost(Category category) {
        return costs.getOrDefault(category, 0L);
    }

    public long totalCost() {
        long total = 0;

        for (long cost : costs.values())
            total += cost;

        return total;
    }

    public long cash() {
        return deposit - totalCost();
    }
}
