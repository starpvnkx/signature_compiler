import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;


public class MyMap {

    public static <Type, Result> List<Result> myMap(List<Type> items, Function<Type, Result> f) {
        List<Result> result = new ArrayList<>();
        for (Type item : items) {
            result.add(f.apply(item));
        }
        return result;
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(1, 2, 3, 4);
        System.out.println(myMap(ints, x -> x * 2));    // [2, 4, 6, 8]        Integer -> Integer
        System.out.println(myMap(ints, x -> x % 2));    // [1, 0, 1, 0]
        System.out.println(myMap(ints, x -> x / 2.0));  // [0.5, 1.0, 1.5, 2.0] Integer -> Double

        List<Double> doubles = List.of(1.0, 2.0, 3.0, 4.0);
        System.out.println(myMap(doubles, x -> x * 2)); // [2.0, 4.0, 6.0, 8.0] Double -> Double
    }
}