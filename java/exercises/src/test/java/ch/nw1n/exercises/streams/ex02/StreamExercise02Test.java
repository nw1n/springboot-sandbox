package ch.nw1n.exercises.streams.ex02;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StreamExercise02Test {

    private final StreamExercise02 exercise = new StreamExercise02();

    private final List<Order> sampleOrders = List.of(
            new Order("ORD-1", "Alice", List.of(
                    new OrderItem("Laptop", 1, 1000.0),
                    new OrderItem("Mouse", 2, 25.0)
            ), true),
            new Order("ORD-2", "Bob", List.of(
                    new OrderItem("Keyboard", 1, 80.0),
                    new OrderItem("Mouse", 1, 25.0)
            ), false),
            new Order("ORD-3", "Alice", List.of(
                    new OrderItem("Monitor", 1, 300.0)
            ), true),
            new Order("ORD-4", "Charlie", List.of(
                    new OrderItem("Desk", 1, 500.0)
            ), true),
            new Order("ORD-5", "Bob", List.of(
                    new OrderItem("Chair", 2, 150.0)
            ), true),
            new Order("ORD-6", "Diana", List.of(
                    new OrderItem("Laptop", 1, 1000.0)
            ), false)
    );

    @Test
    void findDistinctProductNamesReturnsSortedUniqueNames() {
        List<String> result = exercise.findDistinctProductNames(sampleOrders);
        assertEquals(List.of("Chair", "Desk", "Keyboard", "Laptop", "Monitor", "Mouse"), result);
    }

    @Test
    void hasUnpaidOrderOverDetectsMatchingOrder() {
        assertTrue(exercise.hasUnpaidOrderOver(sampleOrders, 500.0));
        assertFalse(exercise.hasUnpaidOrderOver(sampleOrders, 1000.0));
    }

    @Test
    void partitionOrderIdsByPaidSeparatesPaidAndUnpaid() {
        Map<Boolean, List<String>> result = exercise.partitionOrderIdsByPaid(sampleOrders);
        assertEquals(List.of("ORD-1", "ORD-3", "ORD-4", "ORD-5"), result.get(true));
        assertEquals(List.of("ORD-2", "ORD-6"), result.get(false));
    }

    @Test
    void formatCustomerNamesJoinsSortedUniqueNames() {
        assertEquals("Alice, Bob, Charlie, Diana", exercise.formatCustomerNames(sampleOrders));
        assertEquals("", exercise.formatCustomerNames(List.of()));
    }

    @Test
    void findTopCustomersByPaidSpendOrdersByHighestPaidTotal() {
        // Paid totals: Alice = 1350.0, Charlie = 500.0, Bob = 300.0 (Diana has only unpaid → excluded)
        assertEquals(List.of("Alice", "Charlie"), exercise.findTopCustomersByPaidSpend(sampleOrders, 2));
        assertEquals(List.of("Alice", "Charlie", "Bob"), exercise.findTopCustomersByPaidSpend(sampleOrders, 5));
    }
}
