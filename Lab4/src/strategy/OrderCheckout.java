package strategy;

public final class OrderCheckout {
    private PaymentStrategy strategy;

    public OrderCheckout(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void processOrder(int amount) {
        strategy.pay(amount);
    }
}
