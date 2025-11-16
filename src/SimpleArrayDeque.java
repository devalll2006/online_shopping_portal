import java.util.Arrays;

public class SimpleArrayDeque {

    private static final int INITIAL_CAPACITY = 10;
    private CartItem[] items;
    private int size;
    private int front;
    private int rear;

    public SimpleArrayDeque() {
        items = new CartItem[INITIAL_CAPACITY];
        size = 0;
        front = 0;
        rear = 0;
    }

    public void add(int productId, String productName, double price) {
        if (size == items.length) {
            ensureCapacity();
        }
        items[rear] = new CartItem(productId, productName, price);
        rear = (rear + 1) % items.length;
        size++;
    }

    public void addFirst(int productId, String productName, double price) {
        if (size == items.length) {
            ensureCapacity();
        }
        front = (front - 1 + items.length) % items.length;
        items[front] = new CartItem(productId, productName, price);
        size++;
    }

    public void removeLast() {
        if (isEmpty()) {
            System.out.println("Deque is empty. Cannot remove.");
            return;
        }
        rear = (rear - 1 + items.length) % items.length;
        items[rear] = null; // Allow garbage collection
        size--;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public CartItem get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return items[(front + index) % items.length];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Deque is empty.");
            return;
        }
        System.out.println("Deque Contents:");
        for (int i = 0; i < size; i++) {
            CartItem item = get(i);
            System.out.println("Product ID: " + item.getProductId() + ", Name: " + item.getProductName() + ", Price: " + item.getPrice());
        }
    }

    private void ensureCapacity() {
        int newCapacity = items.length * 2;
        CartItem[] newItems = new CartItem[newCapacity];
        for (int i = 0; i < size; i++) {
            newItems[i] = items[(front + i) % items.length];
        }
        items = newItems;
        front = 0;
        rear = size;
    }

    public static class CartItem {
        private int productId;
        private String productName;
        private double price;

        public CartItem(int productId, String productName, double price) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        public int getProductId() {
            return productId;
        }

        public String getProductName() {
            return productName;
        }

        public double getPrice() {
            return price;
        }
    }
}
