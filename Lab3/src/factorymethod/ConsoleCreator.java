package factorymethod;

public class ConsoleCreator extends LoggerCreator{
    @Override
    public Logger createLogger() {
        return new ConsoleLogger();
    }
}
