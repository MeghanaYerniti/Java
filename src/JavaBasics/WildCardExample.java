//wildcard is represented by a "?" and is used when you don’t know or don’t want to specify the exact type.
// 3 Types :
//    => <?>
//    => <? extends Type> -- UpperBound => accepts Type and its sub cls also
//    => <? super Type> -- LowerBound => accepts Type and super cls only

import java.util.ArrayList;
import java.util.List;

public class WildCardExample {
    public static void main(String[] args) {
        System.out.println("Sum of Integer list: " + sumOfNumInList(List.of(1,2,3)));
        System.out.println("Sum of double list: " + sumOfNumInList(List.of(1.1,2.3,3.5)));
        System.out.println("Sum of long list: " + sumOfNumInList(List.of(3l, 4l, 5l)));

        List<Number> numList = new ArrayList<>();
        addSomeIntegers(numList);
    }
    // setting upper bound
    static double sumOfNumInList(List<? extends Number> num) {
        double sum = 0.0;
        for (Number n : num) {
            sum += n.doubleValue(); // converts n into double type
        }
        return sum;
    }
    //setting lower bound
    public static void addSomeIntegers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("List: " + list);
    }
}

