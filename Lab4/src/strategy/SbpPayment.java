package strategy;

public final class SbpPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Оплата черещ СБП по Qr-коду: списано " + amount + " руб");
    }
}
