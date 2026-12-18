package iterator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public final class CartIterator implements Iterator<String> {
    private final List<String> items;
    private int index = 0;

    public CartIterator(List<String> items) {
        this.items = List.copyOf(items);
    }

    @Override
    public boolean hasNext() {
        return index < items.size();
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Товары в корзине закончились");
        }
        return items.get(index++);
    }
}