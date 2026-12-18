import chain.*;
import iterator.*;
import strategy.*;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Strategy ===");
        OrderCheckout checkout = new OrderCheckout(new CardPayment());
        checkout.processOrder(3500);

        checkout.setStrategy(new SbpPayment());
        checkout.processOrder(1200);

        System.out.println("\n=== 2. Chain of Responsibility ===");
        RefundHandler operator = new SupportOperator();
        RefundHandler manager = new ShiftManager();
        operator.setNext(manager);

        operator.handle(2000);
        operator.handle(25000);
        operator.handle(100000);

        System.out.println("\n=== 3. Iterator ===");
        ShoppingCart cart = new ShoppingCart(List.of("Кроссовки", "Худи", "Кепка"));

        Iterator<String> it = cart.iterator();
        while (it.hasNext()) {
            System.out.println("Товар: " + it.next());
        }
    }
}