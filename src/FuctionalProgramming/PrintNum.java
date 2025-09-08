package FuctionalProgramming;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
//main method in main.java
public class PrintNum {
    public static void printAll(List<Integer> l1) { // using stream(), forEach()
//        l1.stream()
//                .forEach(printNum :: print);
//                .forEach(ClassName :: FunctionName)

//        other way of printing
//        l1.stream()
//                .forEach(ele -> System.out.println(ele));

//      we can also try in differ ways
        System.out.println("Numbers in list 1: ");
        l1.forEach(System.out::println);
    }
    private static void print(int n) {
        System.out.println(n);
    }

    public static void printEven(List<Integer> l1) { // using .filter(), lambda expressions
        System.out.println("Even Numbers in list 1: ");
        l1.stream()
                .filter(e -> e % 2 == 0) // or else we can define isEven method and call from here
                .forEach(System.out::println);
    }

    public static void squareOfNum(List<Integer> l1) {  // using .map()
        l1.stream()
                .map(ele -> ele * ele)
                .forEach(System.out::println);
    }

    public static int min(List<Integer> l1) {
        return l1.stream()
                .reduce(Integer.MAX_VALUE, (a,b) -> a<b ? a : b);
    }

    public static int sumOfNum(List<Integer> l1) {
        //return l1.stream().reduce((a,b) -> a+b).orElse(-1);
        return l1.stream().reduce(0,(a,b) -> a+b);
    }
    
    public static int sumOfCubes(List<Integer> l1) {
        return l1.stream().map(ele -> ele*ele*ele).reduce((a,b) -> a+b).orElse(-1);
    }

    public static Optional<Integer> sumOfOdds(List<Integer> l1) {
        return l1.stream().filter(ele -> ele%2 != 0).reduce((a,b) -> a+b);
    }

    public static void printDistinct(List<Integer> l1) { // .distinct()

        System.out.println("Distinct values in list1: ");
        l1.stream().distinct().forEach(System.out::println);
    }

    public static void squares(List<Integer> l1) {
        List<Integer> newL = l1.stream().map(x -> x*x).collect(Collectors.toList());
        System.out.println("Squares in list1: " + newL);
    }
    // Function<Integer, Integer> mappingFunction = x -> x*x;
    public static List<Integer> mapAndCreateNewList(List<Integer> l1, Function<Integer, Integer> mappingFunction) {
        return l1.stream()
                .map(mappingFunction)
                .collect(Collectors.toList());
    }
}
