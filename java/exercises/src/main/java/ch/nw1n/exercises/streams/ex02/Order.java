package ch.nw1n.exercises.streams.ex02;

import java.util.List;

public record Order(String id, String customer, List<OrderItem> items, boolean paid) {

    public double totalAmount() {
        return items.stream()
                .mapToDouble(OrderItem::totalPrice)
                .sum();
    }
}
