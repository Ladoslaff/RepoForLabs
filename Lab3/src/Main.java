import singleton.Settings;
import factorymethod.ConsoleCreator;
import factorymethod.FileCreator;
import factorymethod.LoggerCreator;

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
    }
}