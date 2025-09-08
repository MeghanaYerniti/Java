package FuctionalProgramming;
public class PredicateDemo {
    public static void main(String[] args) {
        MyPredicate<Integer> customPredicate = new MyPredicate<Integer>() {

            public boolean test(Integer x) {
                return x % 2 == 0;
            }

            public void display(Integer x) {
                System.out.println("Checking number: " + x);
            }
        };
        // in predicateExample.java we are using same function for differ predicated
        // here we use same predicate for differ tasks
        // with help of 2 functions in predicate

        customPredicate.display(10);
        System.out.println("Is even? " + customPredicate.test(10));
    }
    interface MyPredicate<T> {
        boolean test(T t);
        void display(T t);
    }
}
