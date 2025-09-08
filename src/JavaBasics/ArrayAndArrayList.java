//import java.util.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayAndArrayList {
    public static void main(String[] args) {
        // Arrays
        int[] n1 = {8,2,9};
        int[] n3 = {1,2,3};
        String[] n2 = new String[3];
        n2[0] = "Hello"; // assignmnet
        n2[1] = "World";
        n2[2] = "Hi";

        //updating
        n1[2] = 3; // n1=[8,2,3]

        System.out.println("Elemets in array n2: ");
        for(String i : n2) {
            System.out.println(i);
        }

        // function of array
        System.out.println("Array length : "+n1.length); //length
        Arrays.sort(n1); // sorting => n1 = [2,3,8]
        Arrays.fill(n1,0); // filling array => n1 = [0,0,0]
        boolean res = Arrays.equals(n1,n3); // equals => obj
        System.out.println(res); //false
        System.out.println("toString method: " + Arrays.toString(n1)); // [0, 0, 0]
        //max and min value using inbuilt functions
        List<String> list = Arrays.asList(n2);
        System.out.println("max value in list: " + Collections.max(list));
        System.out.println("min value in list: " + Collections.min(list));
        max(n3);
        rev(n3);
        arrayListExample();
    }

    public static void max(int[] n) {
        int max = n[0];
        for(int i : n) {
            if(max < i) max = i;
        }
        System.out.println(max);
    }// same for minimum

    public static void rev(int[] n) {
        for(int i = n.length-1; i >= 0; i--) {
            System.out.println(n[i]);
        }
    }
    public static void arrayListExample() {

    }
}

