package testing;



import java.util.Objects;

public final class Coffee {
    private final CoffeeType type;
    private final int beans;
    private final int milk;

    public Coffee(CoffeeType type, int beans, int milk) {
        // Good practice: validate that type isn't null
        this.type = type;
        this.beans = beans;
        this.milk = milk;
    }

    public CoffeeType getType() { return type; }
    public int getBeans() { return beans; }
    public int getMilk() { return milk; }

    @Override
    public String toString() {
        return String.format("Coffee{type=%s, beans=%d, milk=%d}", type, beans, milk);
    }
}