package bridge;

public final class CancelNotification extends Notification{
    public CancelNotification(Channel channel) {
        super(channel);
    }
    @Override
    public void notifyUser(String orderId) {
        channel.send("Ваш заказ №" + orderId + " был отменён.");
    }
}
