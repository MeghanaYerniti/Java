import FuctionalProgramming.PrintNum;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            List<Integer> list1 = List.of(7, 4, 3, 2, 1, 3, 4, 5, 6, 1, 4);
            List<String> list2 = List.of("Hello", "Hi", "World","Coding", "Java");

            PrintNum.printAll(list1);
            PrintNum.printEven(list1);
            PrintNum.squareOfNum(list1);
            int min = PrintNum.min(list1);
            System.out.println("Minimun value in list1: " + min);

            // Optional integer may have or may not have a value
            Optional<Integer> m = list1.stream().reduce((a, b) -> a<b ? a:b);

            // max value => here it will take -1 if no value is there in list
            int max = list1.stream().reduce((a,b) -> a>b ? a:b).orElse(-1);
            System.out.println("Maximun value in list1: " + max);

            //sum of num in list
            int sum = PrintNum.sumOfNum(list1);
            System.out.println("Sum of numbers in list1: " + sum);

            int sumOfCube = PrintNum.sumOfCubes(list1);
            System.out.println("Sum of Cubes of values in list1: " + sumOfCube);

            Optional<Integer> sumOfOdd = PrintNum.sumOfOdds(list1);
            System.out.println("Sum of odd values in list1: " + sumOfOdd);

            PrintNum.printDistinct(list1);

            System.out.println("Sorted order of list2: ");
            list2.stream().sorted().forEach(System.out::println);

            System.out.println("Reverse sorted order of list2: ");
            list2.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

            System.out.println("Sorted order of list2 according to length: ");
            list2.stream().sorted(Comparator.comparing(ele -> ele.length())).forEach(System.out::println);

            System.out.println("Squares of list1 values in list3: ");
            List<Integer> list3 = list1.stream().map(ele -> ele*ele).collect(Collectors.toList());
            System.out.println(list3);

            PrintNum.squares(list1);

            // squares using functional interface
            Function<Integer, Integer> mappingFunction = x -> x*x;
            List<Integer> newL = PrintNum.mapAndCreateNewList(list1, mappingFunction);
            System.out.println("Squares of list value using functional interface: " + newL);

            // supplier => take nothing but return something
            Supplier<Integer> s = () -> 2;
            //Supplier<Integer> s1 = () -> {
            //  return 2;
            // };

            // UnaryOperator
            UnaryOperator<Integer> u = (x) -> 10 * x;
            System.out.println("UnaryOperator to print multiplication with 10: " + u.apply(3));
    }
}

//        List<Integer> numbers = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);
//        Predicate<Integer> isEvenPredicate xx % 2 == 0;
//        Function<Integer, Integer> square Function = x -> x * x;
//        Function<Integer, String> stringOutpuFunction = x -> x + "";
//        Consumer<Integer> sysoutConsumer x -> System.out.println(x); I
//        BinaryOperator<Integer> sumBinaryOperator = (x, y) -> x + y;
