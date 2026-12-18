import adapter.ImperialScale;
import adapter.ScaleAdapter;
import adapter.WeightService;
import bridge.CancelNotification;
import bridge.Channel;
import bridge.EmailChannel;
import bridge.Notification;
import bridge.OrderNotification;
import bridge.TelegramChannel;
import proxy.VideoProxy;
import proxy.VideoService;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Proxy ===");
        VideoService freeUser = new VideoProxy(false);
        VideoService proUser = new VideoProxy(true);

        freeUser.play("Курс по Java");
        proUser.play("Курс по Java");

        System.out.println("\n=== 2. Adapter ===");
        ImperialScale oldScale = new ImperialScale();
        WeightService scaleAdapter = new ScaleAdapter(oldScale);

        System.out.println("Вес посылки в кг: " + scaleAdapter.getWeightKg());

        System.out.println("\n=== 3. Bridge ===");
        Channel telegram = new TelegramChannel();
        Channel email = new EmailChannel();

        Notification orderToTg = new OrderNotification(telegram);
        Notification orderToEmail = new OrderNotification(email);
        Notification cancelToTg = new CancelNotification(telegram);

        orderToTg.notifyUser("1042");
        orderToEmail.notifyUser("1042");
        cancelToTg.notifyUser("1042");
    }
}