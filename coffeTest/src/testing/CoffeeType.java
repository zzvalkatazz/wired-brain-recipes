package testing;

/**
 * Describes the type of coffee that we're going to serve.
 */
public enum CoffeeType {
    ESPRESSO(6, 0),
    LATTE(7, 227),
    FILTER_COFFEE(10, 0);

    private final int requiredBeans;
    private final int requiredMilk;

    CoffeeType(int requiredBeans, int requiredMilk) {
        this.requiredBeans = requiredBeans;
        this.requiredMilk = requiredMilk;
    }

    public int getRequiredBeans() {
        return requiredBeans;
    }

    public int getRequiredMilk() {
        return requiredMilk;
    }
}