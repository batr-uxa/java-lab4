import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface PredicateTask2<T> {
    boolean test(T item);
}

public class GenericMethodsTask2 {

    public static <T> List<T> filter(List<T> source, PredicateTask2<T> predicate) {
        List<T> result = new ArrayList<>();
        if (source == null || predicate == null) {
            return result;
        }
        for (T item : source) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static boolean hasNoPositive(int[] array) {
        if (array == null) {
            return false;
        }
        for (int value : array) {
            if (value > 0) {
                return false;
            }
        }
        return true;
    }

}