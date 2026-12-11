package ch.nw1n.exercises.streams.ex01;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 01: Java Streams Basics.
 *
 * <p>Implement each method using the Java Stream API.
 * Run {@code ./gradlew :java:exercises:test} to verify your solution.
 */
public class StreamExercise01 {

    /**
     * Returns the names of all products that are currently in stock,
     * sorted alphabetically.
     */
    public List<String> findInStockNames(List<Product> products) {
        return products.stream()
                .filter(Product::inStock)
                .sorted(Comparator.comparing(
                        Product::name,
                        String.CASE_INSENSITIVE_ORDER
                ))
                .map(Product::name)
                .collect(Collectors.toList());
    }

    /**
     * Returns the most expensive product in the given category,
     * or {@link Optional#empty()} if no product matches.
     */
    public Optional<Product> findMostExpensiveInCategory(List<Product> products, String category) {
        var sortedProducts = products.stream()
                .filter(product -> category.equals(product.category()))
                .sorted(Comparator.comparing(
                        Product::price
                ))
                .collect(Collectors.toList());
        if (sortedProducts.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(sortedProducts.getLast());
    }

    /**
     * Calculates the total price of all products that are currently in stock.
     */
    public double calculateTotalPriceOfInStock(List<Product> products) {
        return products.stream()
                .filter(Product::inStock)
                .mapToDouble(Product::price)
                .sum();
    }

    /**
     * Groups product names by their category.
     * Example: {"Electronics": ["Laptop", "Mouse"], "Books": ["Clean Code"]}
     */
    public Map<String, List<String>> groupNamesByCategory(List<Product> products) {
        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.mapping(
                                Product::name,
                                Collectors.toList()
                        )
                ));
    }

//    public Map<String, List<String>> groupNamesByCategory(List<Product> products) {
//        var result = new HashMap<String, List<String>>();
//        products.stream()
//                .map(Product::category)
//                .distinct()
//                .forEach(item -> result.put(item, new ArrayList<>()));
//        products.stream()
//                .forEach(
//                        item -> result.get(item.category()).add(item.name())
//                );
//        return result;
//    }
}
