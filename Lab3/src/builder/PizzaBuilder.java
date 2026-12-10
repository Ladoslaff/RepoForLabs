package builder;

public class PizzaBuilder {

    private String size = "Medium";
    private String dough = "Traditional";
    private String sauce = "Tomato";
    private boolean cheese = false;
    private boolean peperoni = false;

    public PizzaBuilder setSize(String size) {
        this.size = size;
        return this;
    }

    public PizzaBuilder setDough(String dough) {
        this.dough = dough;
        return this;
    }

    public PizzaBuilder setSauce(String sauce) {
        this.sauce = sauce;
        return this;
    }

    public PizzaBuilder addCheese() {
        this.cheese = true;
        return this;

    }

    public PizzaBuilder addPepperoni() {
        this.peperoni = true;
        return this;
    }

    public Pizza build() {
        return new Pizza(size, dough, sauce, cheese, peperoni);
    }
}