package pl.vanta.adventofcode;

import java.util.Objects;

/**
 * Two elements where order does not matter: {@code of(a, b)} equals {@code of(b, a)} and has the same hash code,
 * so pairs can be used in sets and as map keys.
 */
public record UnorderedPair<T>(T first, T second) {

    public UnorderedPair {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
    }

    public static <T> UnorderedPair<T> of(T a, T b) {
        return new UnorderedPair<>(a, b);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UnorderedPair<?>(Object otherFirst, Object otherSecond)
                && (first.equals(otherFirst) && second.equals(otherSecond)
                || first.equals(otherSecond) && second.equals(otherFirst));
    }

    // Symmetric in the two elements, so swapping them keeps the hash code
    @Override
    public int hashCode() {
        return first.hashCode() + second.hashCode();
    }

}
