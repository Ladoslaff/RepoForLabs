package bridge;

public final class EmailChannel implements Channel{
    @Override
    public void send(String message){
        System.out.println("[Email] " + message);
    }
}
