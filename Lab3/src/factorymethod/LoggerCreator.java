package factorymethod;

public abstract class LoggerCreator {
    public abstract Logger createLogger();

    public void logMessage(String message){
        Logger logger = createLogger();
        logger.log(message);
    }
}
