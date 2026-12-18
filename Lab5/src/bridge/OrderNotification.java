package bridge;

public final class OrderNotification extends Notification{
    public OrderNotification(Channel channel){
        super(channel);
    }
    @Override
    public void notifyUser(String orderId){
        channel.send("Ваш заказ №" + orderId + " успешно оформлен!");
    }
}
