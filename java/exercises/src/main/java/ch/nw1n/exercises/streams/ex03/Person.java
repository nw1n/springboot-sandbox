package ch.nw1n.exercises.streams.ex03;

import java.util.Optional;

public record Person(String name, Optional<String> email, Optional<Address> address) {
}
