package ch.nw1n.exercises.streams.ex02;

import ch.nw1n.exercises.streams.ex01.Product;

import java.util.*;

/**
 * Exercise 02: Intermediate Java Streams (flatMap, matching, partitioning, joining, top-N).
 *
 * <p>Implement each method using the Java Stream API.
 * Run {@code ./gradlew :java:exercises:test --tests "*StreamExercise02Test"} to verify your solution.
 */
public class StreamExercise02 {

    /**
     * Returns all distinct product names across all orders, sorted alphabetically.
     */
    public List<String> findDistinctProductNames(List<Order> orders) {
        var productNames = new HashSet<String>();
        orders.stream().forEach(
                item -> item.items().stream().forEach(
                        prod -> {
                            productNames.add(prod.productName());
                        }
                )
        );
        return productNames.stream()
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    /**
     * Returns {@code true} if there is at least one unpaid order whose total amount
     * is strictly greater than {@code threshold}.
     */
    public boolean hasUnpaidOrderOver(List<Order> orders, double threshold) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Partitions order IDs into two groups: {@code true} for paid orders and {@code false} for unpaid orders.
     */
    public Map<Boolean, List<String>> partitionOrderIdsByPaid(List<Order> orders) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns a comma-separated string (e.g. {@code "Alice, Bob, Charlie"}) of all
     * distinct customer names, sorted alphabetically.
     */
    public String formatCustomerNames(List<Order> orders) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns the top {@code limit} customers by total spend across their <b>paid</b> orders,
     * ordered from highest spend to lowest spend.
     */
    public List<String> findTopCustomersByPaidSpend(List<Order> orders, int limit) {
        throw new UnsupportedOperationException("TODO");
    }
}
