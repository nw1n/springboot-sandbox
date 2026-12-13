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
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    /**
     * Returns all present zip codes ,
     * sorted alphabetically.
     */
    public List<String> collectZipCodes(List<Person> people) {
        return people.stream()
                .map(Person::address)
                .flatMap(Optional::stream)
                .map(Address::zipCode)
                .flatMap(Optional::stream)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    /**
     * Finds the email of the first person with the given name (case-sensitive).
     * Returns empty if no such person exists or they have no email.
     */
    public Optional<String> findEmailByName(List<Person> people, String name) {
        return people.stream()
                .filter(e -> e.name().equals(name))
                .map(Person::email)
                .flatMap(Optional::stream)
                .findFirst();
    }

    /**
     * Returns a map from city → list of person names living there (encounter order).
     * People without an address are excluded.
     */
    public Map<String, List<String>> groupNamesByCity(List<Person> people) {
        var cities = new HashMap<String, List<String>>();
        people.stream()
                .filter(e -> e.address().isPresent())
                .forEach(
                        e -> {
                            var cityName = e.address().get().city();
                            if (!cities.containsKey(cityName)) {
                                cities.put(cityName, new ArrayList<String>());
                            }
                            cities.get(cityName).add(e.name());
                        });
        return cities;
    }
}
