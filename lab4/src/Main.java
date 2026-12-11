import java.util.*;

public class Main {
    public static <U> void printValue(Storage<U> storage, U alternative) {
        U result = storage.getOrElse(alternative);
        System.out.println(result);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int zadacha = 10;
        while (zadacha != 0) {
            try {
                System.out.println(" 1. без null\n 2. Line\n 3. LineShift\nGenericMethods:\n 4. Function\n 5. Filter \n 6. reduce \n 7. collect");
                zadacha = scanner.nextInt();
                scanner.nextLine();
                switch (zadacha) {
                    case 1: {
                        Storage<Integer> intNullStorage = new Storage<>(null);
                        printValue(intNullStorage, 0);

                        Storage<Integer> int99Storage = new Storage<>(99);
                        printValue(int99Storage, -1);

                        Storage<String> strNullStorage = new Storage<>(null);
                        printValue(strNullStorage, "default");

                        Storage<String> strHelloStorage = new Storage<>("hello");
                        printValue(strHelloStorage, "hello world");
                        break;
                    } case 2: {
                        Point3D p1 = new Point3D(1, 2, 3);
                        Point3D p2 = new Point3D(4, 6, 8);

                        Line<Point3D> line3D = new Line<>(p1, p2);
                        System.out.println(line3D);

                        line3D.setEnd(new Point3D(10, 12, 15));
                        Point3D retrievedEnd = line3D.getEnd();
                        System.out.println("Конечная точка: " + retrievedEnd);
                        break;
                    } case 3: {
                        Line<Point> linePos = new Line<>(new Point(5, 2), new Point(8, 2));
                        LineShift.shiftStartBy10(linePos);
                        System.out.println(linePos);

                        Line<Point> lineNeg = new Line<>(new Point(-7, 0), new Point(3, 4));
                        LineShift.shiftStartBy10(lineNeg);
                        System.out.println(lineNeg);

                        Line<Point3D> line3D = new Line<>(new Point3D(-7, 1, 5), new Point3D(2, 3, 4));
                        LineShift.shiftStartBy10(line3D);
                        System.out.println(line3D);
                        break;
                    } case 4: {
                        List<String> words = List.of("qwerty", "asdfg", "zx");
                        List<Integer> lengths = GenericMethodsTask1.map(words, String::length);
                        System.out.println("1. Длины строк: " + lengths);

                        List<Integer> numbers = List.of(1, -3, 7);
                        List<Integer> absNumbers = GenericMethodsTask1.map(numbers, n -> n < 0 ? -n : n);
                        System.out.println("2. Неотрицательные числа: " + absNumbers);

                        List<int[]> arrays = Arrays.asList(
                                new int[]{1, 5, 2},
                                new int[]{-10, -3, -20},
                                new int[]{42, 0, 19}
                        );
                        List<Integer> maxValues = GenericMethodsTask1.map(arrays, GenericMethodsTask1::maxInArray);
                        System.out.println("3. Максимумы массивов: " + maxValues);
                        break;
                    } case 5: {
                        List<String> words = List.of("qwerty", "asdfg", "zx");
                        List<String> atLeastThree = GenericMethodsTask2.filter(words, s -> s.length() >= 3);
                        System.out.println("1. Строки >= 3 символов: " + atLeastThree);

                        List<Integer> numbers = List.of(1, -3, 7);
                        List<Integer> nonPositive = GenericMethodsTask2.filter(numbers, n -> n <= 0);
                        System.out.println("2. Без положительных элементов: " + nonPositive);

                        List<int[]> arrays = Arrays.asList(
                                new int[]{1, -2, -3},
                                new int[]{-5, 0, -1},
                                new int[]{-10, -20}
                        );
                        List<int[]> filteredArrays = GenericMethodsTask2.filter(arrays, GenericMethodsTask2::hasNoPositive);
                        System.out.print("3. Массивы без положительных чисел: ");
                        for (int[] arr : filteredArrays) {
                            System.out.print(Arrays.toString(arr) + " ");
                        }
                        System.out.println();
                        break;
                    } case 6: {
                        List<String> words = List.of("qwerty", "asdfg", "zx");
                        System.out.println("1. Строка: " + GenericMethodsTask3.reduce(words, (a, b) -> a + b, ""));

                        List<Integer> numbers = List.of(1, -3, 7);
                        System.out.println("2. Сумма: " + GenericMethodsTask3.reduce(numbers, Integer::sum, 0));

                        List<List<Integer>> listOfLists = List.of(List.of(1, 2, 3), List.of(), List.of(4, 5));
                        List<Integer> sizes = GenericMethodsTask1.map(listOfLists, List::size);
                        System.out.println("3. Всего элементов: " + GenericMethodsTask3.reduce(sizes, Integer::sum, 0));

                        System.out.println("Пустой список: " + GenericMethodsTask3.reduce(List.<Integer>of(), Integer::sum, 0));
                        break;
                    } case 7: {
                        List<Integer> numbers = List.of(1, -3, 7);
                        Map<String, List<Integer>> partitioned = GenericMethodsTask4.collect(
                                numbers,
                                () -> {
                                    Map<String, List<Integer>> map = new HashMap<>();
                                    map.put("positive", new ArrayList<>());
                                    map.put("negative", new ArrayList<>());
                                    return map;
                                },
                                (map, n) -> {
                                    if (n > 0) {
                                        map.get("positive").add(n);
                                    } else if (n < 0) {
                                        map.get("negative").add(n);
                                    }
                                }
                        );
                        System.out.println("1. Положительные и отрицательные: " + partitioned);

                        List<String> wordsForGrouping = List.of("qwerty", "asdfg", "zx", "qw");
                        Map<Integer, List<String>> groupedByLength = GenericMethodsTask4.collect(
                                wordsForGrouping,
                                HashMap::new,
                                (map, word) -> map.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word)
                        );
                        System.out.println("2. Сгруппированные по длине: " + groupedByLength.values());

                        List<String> wordsWithDuplicates = List.of("qwerty", "asdfg", "qwerty", "qw");
                        Set<String> uniqueWords = GenericMethodsTask4.collect(
                                wordsWithDuplicates,
                                LinkedHashSet::new, // или HashSet::new
                                Set::add
                        );
                        System.out.println("3. Набор уникальных строк: " + uniqueWords);
                    }
                }
            } catch (Exception e) {
                System.out.println("Неверный ввод");
                scanner.next();
            }
        }
    }
}
