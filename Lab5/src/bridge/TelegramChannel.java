package bridge;

public final class TelegramChannel implements Channel{
    @Override
    public void send(String message){
        System.out.println("[Telegram] " + message);
    }
}
