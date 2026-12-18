package bridge;

public abstract class Notification {
    protected final Channel channel;
    public Notification(Channel channel) {
        this.channel = channel;
    }
    public abstract void notifyUser(String orderId);
}
