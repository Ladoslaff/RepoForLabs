package iterator;

import java.util.Iterator;
import java.util.List;

public final class ShoppingCart implements Iterable<String> {
    private final List<String> items;

    public ShoppingCart(List<String> items) {
        this.items = List.copyOf(items);
    }

    @Override
    public Iterator<String> iterator() {
        return new CartIterator(items);
    }
}