import builder.Pizza;
import builder.PizzaBuilder;
import builder.PizzaDirector;
import singleton.Settings;
import factorymethod.ConsoleCreator;
import factorymethod.FileCreator;
import factorymethod.LoggerCreator;
import abstractfactory.Application;
import abstractfactory.GuiFactory;
import abstractfactory.MacFactory;
import abstractfactory.WindowsFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Singleton ===");
        Settings s1 = Settings.getInstance();
        Settings s2 = Settings.getInstance();
        s1.setTheme("dark");
        System.out.println("Тема s2: " + s2.getTheme());
        System.out.println("Один и тот же объект: " + (s1 == s2));

        System.out.println("\n=== 2. Factory Method ===");
        LoggerCreator creator = new ConsoleCreator();
        creator.logMessage("Приложение запущено");

        creator = new FileCreator("app.log");
        creator.logMessage("Ошибка соединения");

        System.out.println("\n=== 3. Abstract Factory ===");
        GuiFactory winFactory = new WindowsFactory();
        Application winApp = new Application(winFactory);
        winApp.paint();

        GuiFactory macFactory = new MacFactory();
        Application macApp = new Application(macFactory);
        macApp.paint();

        System.out.println("\n=== 4. Builder ===");
        Pizza customPizza = new PizzaBuilder()
                .setSize("Small")
                .addCheese()
                .addPepperoni()
                .build();
        System.out.println("Кастомная: " + customPizza);
        PizzaDirector director = new PizzaDirector();
        Pizza margherita = director.makeMargherita(new PizzaBuilder());
        System.out.println("От директора: " + margherita);
    }
}