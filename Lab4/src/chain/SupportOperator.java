package chain;

public final class SupportOperator implements RefundHandler{
    private RefundHandler next;
    @Override
    public void setNext(RefundHandler next) {
        this.next = next;
    }
    @Override
    public void handle(int amount) {
        if (amount <= 5000) {
            System.out.println("Оператор поддержки одобрил возврат на " + amount + " руб.");
        } else if (next != null) {
            next.handle(amount);
        } else {
            System.out.println("Возврат на " + amount + " руб. отклонён: некому обработать.");
        }
    }
}
