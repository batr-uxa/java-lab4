import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface FunctionTask1<T, P> {
    P apply(T item);
}

public class GenericMethodsTask1 {

    public static <T, P> List<P> map(List<T> source, FunctionTask1<T, P> function) {
        List<P> result = new ArrayList<>();
        if (source == null || function == null) {
            return result;
        }
        for (T item : source) {
            result.add(function.apply(item));
        }
        return result;
    }

    public static int maxInArray(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Массив пуст или равен null");
        }
        int max = array[0];
        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

}