package FuctionalProgramming;
import java.util.List;
import java.util.function.Predicate;

public class PredicateExample {

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);

        Predicate<? super Integer> evenPredicate = x -> x % 2 == 0;
        filterAndPrint(numbers, evenPredicate);

        Predicate<? super Integer> oddPredicate = x -> x % 2 != 0;
        filterAndPrint(numbers, oddPredicate);
    }

    private static void filterAndPrint(List<Integer> n, Predicate<? super Integer> predicate) {
        n.stream()
                .filter(predicate)
                .forEach(System.out::println);
        // here we are using same function for differ predicated
        // in predicateDemo.java we use same predicate for differ tasks
        // with help of 2 functions in predicate
    }
}
