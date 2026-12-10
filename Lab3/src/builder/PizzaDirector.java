package builder;

public class PizzaDirector {
    public Pizza makeMargherita(PizzaBuilder builder) {
        return builder
                .setSize("Large")
                .setDough("Thin")
                .setSauce("Tomato")
                .addCheese()
                .build();
    }

    public Pizza makePeperoni(PizzaBuilder builder) {
        return builder
                .setSize("Large")
                .setDough("Traditional")
                .setSauce("BBQ")
                .addCheese()
                .addPepperoni()
                .build();
    }
}