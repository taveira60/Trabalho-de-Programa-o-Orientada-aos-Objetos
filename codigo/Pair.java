import java.io.Serializable;
import java.util.Objects;

public class Pair<K1, K2> implements Serializable {
    private final K1 first;
    private final K2 second;

    public Pair(K1 first, K2 second) {
        this.first = first;
        this.second = second;
    }

    public K1 getFirst() {
        return first;
    }

    public K2 getSecond() {
        return second;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Pair<?, ?> other = (Pair<?, ?>) obj;
        return Objects.equals(first, other.first) &&
                Objects.equals(second, other.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }

    public Pair<K1, K2> clone() {
        return new Pair<>(first, second);
    }
}