package ch.nw1n.exercises.streams.ex03;

import java.util.Optional;

public record Address(String city, Optional<String> zipCode) {
}
