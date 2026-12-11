import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@FunctionalInterface
interface CollectionFactoryTask4<P> {
    P create();
}

@FunctionalInterface
interface AccumulatorTask4<P, T> {
    void add(P target, T element);
}

public class GenericMethodsTask4 {

    public static <T, P> P collect(
            List<T> source,
            CollectionFactoryTask4<P> factory,
            AccumulatorTask4<P, T> accumulator
    ) {
        Objects.requireNonNull(factory, "Фабрика коллекции не должна быть null");
        Objects.requireNonNull(accumulator, "Аккумулятор не должен быть null");

        P result = factory.create();
        if (source != null) {
            for (T element : source) {
                accumulator.add(result, element);
            }
        }
        return result;
    }

}