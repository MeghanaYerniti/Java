package FuctionalProgramming;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionalInterface {
    public static void main(String[] args) {
        List<Integer> list = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);
        squareOfEven(list);
    }
    private static void squareOfEven(List<Integer> l1) {
        Predicate<Integer> isEven = x -> x%2==0;
        // using new Predicate<T>() {...} => used before Java8
        // mainly for multiline code n complex code
        Predicate<Integer> isEven2 = new Predicate<Integer>() {
            public boolean test(Integer n) {
                return n%2 == 0;
            }
        }; // used as .filter(isEven2)

        Function<Integer, Integer> square = x -> x*x;
        Function<Integer, Integer> square2 = new Function<Integer, Integer>() {
            public Integer apply(Integer n) {
                return n*n;
            }
        };

        Consumer<Integer> print = System.out :: println;
        Consumer<Integer> print2 = new Consumer<Integer>() {
            public void accept(Integer n) {
                System.out.println(n);
            }
        };

        l1.stream().filter(isEven).map(square).forEach(print);
    }

}
