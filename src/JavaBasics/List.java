import java.util.ArrayList;

public class List {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        //list l = new list();
        newList();
    }
    public static void newList(){

        //Array
        int[] n = new int[2];
        String[] fruits = {"Apple", "Banana"};
        n[0] = 1;
        n[1] = 2;
        System.out.println("Array : ");
        for(int i : n) {
            System.out.println(i);
        }

        // list
        java.util.List<String> l = java.util.List.of("Apple","Bat", "Cat");
        System.out.println("List : ");
        System.out.println(l);

        // arrayList
        java.util.List<String> l1 = new ArrayList<>();
        l1.add("Apple");
        System.out.println("ArrayList : ");
        System.out.println(l1);
    }
}