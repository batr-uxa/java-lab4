import java.util.List;
import java.util.Objects;

@FunctionalInterface
interface ReducerTask3<T> {
    T reduce(T accumulator, T current);

    default T defaultIdentity() {
        return null;
    }
}

public class GenericMethodsTask3 {

    public static <T> T reduce(List<T> source, ReducerTask3<T> reducer, T identity) {
        T result = identity;
        if (source == null || source.isEmpty() || reducer == null) {
            return result;
        }
        for (T item : source) {
            result = reducer.reduce(result, item);
        }
        return result;
    }

    public static <T> T reduce(List<T> source, ReducerTask3<T> reducer) {
        Objects.requireNonNull(reducer, "Reducer не должен быть null");
        if (source == null || source.isEmpty()) {
            return reducer.defaultIdentity();
        }
        T result = source.get(0);
        for (int i = 1; i < source.size(); i++) {
            result = reducer.reduce(result, source.get(i));
        }
        return result;
    }


}