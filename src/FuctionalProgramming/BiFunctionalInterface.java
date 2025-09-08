package FuctionalProgramming;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class BiFunctionalInterface {
    public static void main(String[] args) {

        BiPredicate<Integer, Integer> bp = (n1, n2) -> {
            return (n1+n2) % 2 == 0;
        };
        System.out.println(bp.test(7, 3));

        BiFunction<Integer, String, Integer> bf = (n1, s) -> {
            int n2 = s.length();
            return n1 + n2;
        };
        System.out.println(bf.apply(3,"Hi"));

        BiConsumer<String, Integer> bc = (s, n) -> {
            System.out.println("Name: " + s);
            System.out.println("Age: " + n);
        };
        bc.accept("Ani", 21);
    }
}
