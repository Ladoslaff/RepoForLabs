package builder;

public class Pizza {
    private final String size;
    private final String dough;
    private final String sauce;
    private final boolean cheese;
    private final boolean peperoni;

    Pizza(String size, String dough, String sauce, boolean cheese, boolean peperoni) {
        this.size = size;
        this.dough = dough;
        this.sauce = sauce;
        this.cheese = cheese;
        this.peperoni = peperoni;
    }

    @Override
    public String toString() {
        return "Pizza {" +
                "size='" + size + '\'' +
                ", dough='" + dough + '\'' +
                ", sauce='" + sauce + '\'' +
                ", cheese=" + cheese +
                ", peperoni=" + peperoni +
                '}';
    }
}