import java.util.Arrays;

public class CustomStack<T> {
    private static final int DEFAULT = 4;
    private int current;
    private T[] items;

    CustomStack() {
        this(DEFAULT);
    }

    CustomStack(int initial) {
        current = 0;
        items = (T[]) (new Object[initial]);
    }

    public void push(T element) {
        if (size() == items.length)
            expand();
        items[current] = element;
        current++;
    }

    public void expand() {
        items = Arrays.copyOf(items, items.length * 2);
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot pop.");
            return null;
        }
        current--;
        T out = items[current];
        items[current] = null;
        return out;
    }

    public void clear() {
        for (int i = 0; i < current; i++) {
            items[i] = null;
        }
        current = 0;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot peek.");
            return null;
        }
        return items[current - 1];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        System.out.println("Stack Elements: ");
        for (int i = 0; i < current; i++)
            System.out.println(items[i] + " ");
        System.out.println();
    }

    public boolean isEmpty() {
        return current == 0;
    }

    public int size() {
        return current;
    }
}
