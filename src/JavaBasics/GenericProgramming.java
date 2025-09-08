// can be used for clas, method and obj
import java.util.ArrayList;

public class GenericProgramming {
   public static void main(String[] args) {
        myCustomList<String> l1 = new myCustomList<>() ;
        l1.add("a");
        l1.add("b");
        l1.printList();

        myCustomList<Integer> l2 = new myCustomList<>();
        l2.add(1);
        l2.add(2);
        l2.printList();

        // calling generic method
       squareValue(1);
       squareValue(3.14);

    }
    // generic method
    public static <X extends Number>void squareValue(X value) {
       double res = value.doubleValue() *value.doubleValue();
       System.out.println("Square value: " + res);
    }
}
class myCustomList<T>{ // here if we use <T extends Number> then it will allow only number dataType
    ArrayList<T> list = new ArrayList<>();
    public void add(T t){
        list.add(t);
    }
    public void remove(T t){
        list.remove(t);
    }
    public void printList() {
        System.out.println(list);
    }
}