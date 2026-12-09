package factorymethod;

public class FileCreator extends LoggerCreator{
    private final String filePath;

    public FileCreator(String filePath){
        this.filePath = filePath;
    }
    @Override
    public Logger createLogger(){
        return new FileLogger(filePath);
    }
}
