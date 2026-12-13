package ch.nw1n.exercises.streams.ex02;

import ch.nw1n.exercises.streams.ex01.Product;

import java.sql.Array;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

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
        // experiment with streams flatmaü
        var myStreams = orders.stream();
        var myArrayStreams = new ArrayList();
        myStreams.forEach(e -> {
                myArrayStreams.add(e.items().stream());
        });
        var flatMappedStream = myArrayStreams.stream().flatMap(es -> es);
        var flatMappedItems = flatMappedStream.collect(Collectors.toList());
        var x = 1;

        // experiment with .map only
        var res = orders.stream()
                .map(order -> order.items().stream())
                .toList();
        var resCollapsed = res.stream().flatMap(e -> e).collect(Collectors.toList());

        // solve task
        return orders.stream()
                .flatMap(order -> order.items().stream())
                .map(OrderItem::productName)
                .distinct()
                .sorted()
                .toList();
    }

    /**
     * Returns {@code true} if there is at least one unpaid order whose total amount
     * is strictly greater than {@code threshold}.
     */
    public boolean hasUnpaidOrderOver(List<Order> orders, double threshold) {
        return orders.stream()
                .anyMatch(e ->  !e.paid() && e.totalAmount() > threshold);
        /*
        var paidTotalsOverT = orders.stream()
                .filter(e -> !e.paid())
                .filter(e -> e.totalAmount() > threshold)
                .map(Order::totalAmount)
                .toList();
        return !paidTotalsOverT.isEmpty();
        */
    }

    /**
     * Partitions order IDs into two groups: {@code true} for paid orders and {@code false} for unpaid orders.
     */
    public Map<Boolean, List<String>> partitionOrderIdsByPaid(List<Order> orders) {
        return orders.stream().collect(
                Collectors.partitioningBy(
                        Order::paid,
                        Collectors.mapping(Order::id, Collectors.toList())
                )
        );

        /*
        var result = new HashMap<Boolean, List<String>>();
        var paid = new ArrayList<String>();
        var unpaid = new ArrayList<String>();
        orders.stream().forEach(
                e -> {
                    if (e.paid()) {
                        paid.add(e.id());
                    } else {
                        unpaid.add(e.id());
                    }
                }
        );
        result.put(false, unpaid);
        result.put(true, paid);
        return result;
        */
    }

    /**
     * Returns a comma-separated string (e.g. {@code "Alice, Bob, Charlie"}) of all
     * distinct customer names, sorted alphabetically.
     */
    public String formatCustomerNames(List<Order> orders) {
        return orders.stream()
                .map(Order::customer)
                .distinct()
                .sorted(Comparator.comparing(
                        e -> e,
                        String.CASE_INSENSITIVE_ORDER
                ))
                .collect(Collectors.joining(", "));
    }

    /**
     * Returns the top {@code limit} customers by total spend across their <b>paid</b> orders,
     * ordered from highest spend to lowest spend.
     *
     * <p>Customers with no paid orders (zero paid spend) must be excluded.
     */
    public List<String> findTopCustomersByPaidSpend(List<Order> orders, int limit) {
        var customers = orders.stream()
                .map(Order::customer)
                .collect(Collectors.toSet());
        var totalSpendByCustomer = new HashMap<String, Double>();
        customers.stream().forEach(
                e -> {
                    totalSpendByCustomer.put(e, 0.0);
                }
        );
        var paid = orders.stream().filter(Order::paid).toList();
        paid.stream()
                .forEach(
                        e -> {
                            var newAmount = totalSpendByCustomer.get(e.customer()) + e.totalAmount();
                            totalSpendByCustomer.put(e.customer(), newAmount);
                        }
                );
        var amountsUnsorted = new ArrayList<CustomerAmount>();
        totalSpendByCustomer.entrySet().stream().forEach(
                e -> {
                    amountsUnsorted.add(new CustomerAmount(e.getKey(), e.getValue()));
                }
        );
        return amountsUnsorted.stream()
                .sorted(Comparator.comparing(CustomerAmount::amount, Comparator.reverseOrder()))
                .filter(e -> e.amount > 0)
                .map(CustomerAmount::customer)
                .limit(limit)
                .toList();
    }

    private record CustomerAmount(String customer, Double amount) {

    }
}
