package chain;

public interface RefundHandler {
    void setNext(RefundHandler next);
    void handle(int amount);
}
