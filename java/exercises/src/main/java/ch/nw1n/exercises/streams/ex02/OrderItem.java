package ch.nw1n.exercises.streams.ex02;

public record OrderItem(String productName, int quantity, double unitPrice) {

    public double totalPrice() {
        return quantity * unitPrice;
    }
}
