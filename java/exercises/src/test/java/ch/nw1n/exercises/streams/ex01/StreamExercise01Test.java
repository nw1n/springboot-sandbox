package ch.nw1n.exercises.streams.ex01;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StreamExercise01Test {

    private final StreamExercise01 exercise = new StreamExercise01();

    private final List<Product> sampleProducts = List.of(
            new Product("Laptop", "Electronics", 1200.0, true),
            new Product("Mouse", "Electronics", 25.0, true),
            new Product("Monitor", "Electronics", 350.0, false),
            new Product("Clean Code", "Books", 40.0, true),
            new Product("Effective Java", "Books", 45.0, false),
            new Product("Desk", "Furniture", 300.0, true)
    );

    @Test
    void findInStockNamesReturnsSortedNames() {
        List<String> result = exercise.findInStockNames(sampleProducts);
        assertEquals(List.of("Clean Code", "Desk", "Laptop", "Mouse"), result);
    }

    @Test
    void findInStockNamesHandlesEmptyList() {
        assertEquals(List.of(), exercise.findInStockNames(List.of()));
    }

    @Test
    void findMostExpensiveInCategoryReturnsHighestPricedProduct() {
        Optional<Product> result = exercise.findMostExpensiveInCategory(sampleProducts, "Electronics");
        assertTrue(result.isPresent());
        assertEquals("Laptop", result.get().name());
    }

    @Test
    void findMostExpensiveInCategoryReturnsEmptyWhenNoMatch() {
        Optional<Product> result = exercise.findMostExpensiveInCategory(sampleProducts, "Toys");
        assertTrue(result.isEmpty());
    }

    @Test
    void calculateTotalPriceOfInStockSumsOnlyInStockProducts() {
        double total = exercise.calculateTotalPriceOfInStock(sampleProducts);
        assertEquals(1565.0, total, 0.001);
    }

    @Test
    void calculateTotalPriceOfInStockReturnsZeroForEmptyList() {
        assertEquals(0.0, exercise.calculateTotalPriceOfInStock(List.of()), 0.001);
    }

    @Test
    void groupNamesByCategoryGroupsCorrectly() {
        Map<String, List<String>> grouped = exercise.groupNamesByCategory(sampleProducts);
        assertEquals(
                Map.of(
                        "Electronics", List.of("Laptop", "Mouse", "Monitor"),
                        "Books", List.of("Clean Code", "Effective Java"),
                        "Furniture", List.of("Desk")
                ),
                grouped
        );
    }
}
