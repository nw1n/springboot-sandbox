package ch.nw1n.exercises.streams.ex03;

import java.util.*;

/**
 * Exercise 03: Optional streams and flatMap.
 *
 * <p>Implement each method using the Java Stream API and {@link Optional}.
 * Key techniques to practice:
 * <ul>
 *   <li>{@code flatMap(optional -> optional.stream())} / {@code flatMap(Optional::stream)}</li>
 *   <li>{@link Optional#flatMap} for nested Optionals</li>
 *   <li>Combining {@code Stream.flatMap} with {@code Optional.stream()}</li>
 * </ul>
 *
 * <p>Run {@code ./gradlew :java:exercises:test --tests "*StreamExercise03Test"} to verify your solution.
 */
public class StreamExercise03 {

    /**
     * Returns all present email addresses, sorted alphabetically.
     */
    public List<String> collectEmails(List<Person> people) {
        return people.stream()
                .map(Person::email)
                .flatMap(Optional::stream)
                .sorted()
                .toList();
    }

    /**
     * Returns distinct city names of people who have an address, sorted alphabetically.
     */
    public List<String> collectCities(List<Person> people) {
        return people.stream()
                .map(Person::address)
                .flatMap(Optional::stream)
                .map(Address::city)
                .distinct()
                .sorted(
                        String.CASE_INSENSITIVE_ORDER
                )
                .toList();
    }

    /**
     * Returns all present zip codes (nested Optional: Person → Address → zipCode),
     * sorted alphabetically.
     */
    public List<String> collectZipCodes(List<Person> people) {
        // TODO
        return List.of();
    }

    /**
     * Finds the email of the first person with the given name (case-sensitive).
     * Returns empty if no such person exists or they have no email.
     * {@code Optional<Optional<String>>}.
     */
    public Optional<String> findEmailByName(List<Person> people, String name) {
        // TODO
        return Optional.empty();
    }

    /**
     * Returns a map from city → list of person names living there (encounter order).
     * People without an address are excluded.
     */
    public Map<String, List<String>> groupNamesByCity(List<Person> people) {
        // TODO
        return Map.of();
    }
}
