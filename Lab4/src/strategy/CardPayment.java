package strategy;

public final class CardPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Оплата картой: списано " + amount + " руб.");
    }
}
