import java.util.*;
class OrderItem {
    private final String name;
    private final int quantity;

    OrderItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
}

class Order {
    private final int orderId;
    private final List<OrderItem> items;

    Order(int orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public void addItem(String name, int quantity) {
        items.add(new OrderItem(name, quantity));
    }
}

public class composition {
    public static void main(String[] args) {
        Order order = new Order(101);
        order.addItem("Pizza", 2);
        order.addItem("Burger", 1);
        order.addItem("Cold Drink", 3);
    }
}
