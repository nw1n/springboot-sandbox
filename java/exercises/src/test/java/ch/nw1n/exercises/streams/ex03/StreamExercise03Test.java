package ch.nw1n.exercises.streams.ex03;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StreamExercise03Test {

    private final StreamExercise03 exercise = new StreamExercise03();

    private final List<Person> samplePeople = List.of(
            new Person("Alice", Optional.of("alice@example.com"),
                    Optional.of(new Address("Zurich", Optional.of("8001")))),
            new Person("Bob", Optional.empty(),
                    Optional.of(new Address("Bern", Optional.empty()))),
            new Person("Charlie", Optional.of("charlie@example.com"),
                    Optional.empty()),
            new Person("Diana", Optional.of("diana@example.com"),
                    Optional.of(new Address("Zurich", Optional.of("8004")))),
            new Person("Eve", Optional.empty(),
                    Optional.of(new Address("Geneva", Optional.of("1200"))))
    );

    @Test
    void collectEmailsReturnsPresentEmailsSorted() {
        assertEquals(
                List.of("alice@example.com", "charlie@example.com", "diana@example.com"),
                exercise.collectEmails(samplePeople)
        );
    }

    @Test
    void collectEmailsHandlesEmptyList() {
        assertEquals(List.of(), exercise.collectEmails(List.of()));
    }

    @Test
    void collectCitiesReturnsDistinctSortedCities() {
        assertEquals(List.of("Bern", "Geneva", "Zurich"), exercise.collectCities(samplePeople));
    }

    @Test
    void collectZipCodesReturnsPresentZipsSorted() {
        assertEquals(List.of("1200", "8001", "8004"), exercise.collectZipCodes(samplePeople));
    }

    @Test
    void findEmailByNameReturnsEmailWhenPresent() {
        assertEquals(Optional.of("alice@example.com"), exercise.findEmailByName(samplePeople, "Alice"));
    }

    @Test
    void findEmailByNameReturnsEmptyWhenPersonHasNoEmail() {
        assertTrue(exercise.findEmailByName(samplePeople, "Bob").isEmpty());
    }

    @Test
    void findEmailByNameReturnsEmptyWhenPersonMissing() {
        assertTrue(exercise.findEmailByName(samplePeople, "Frank").isEmpty());
    }

    @Test
    void groupNamesByCityGroupsPeopleWithAddress() {
        Map<String, List<String>> result = exercise.groupNamesByCity(samplePeople);
        assertEquals(List.of("Alice", "Diana"), result.get("Zurich"));
        assertEquals(List.of("Bob"), result.get("Bern"));
        assertEquals(List.of("Eve"), result.get("Geneva"));
        assertEquals(3, result.size());
    }
}
