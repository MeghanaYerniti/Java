import java.util.Scanner;

public class Gcd {

    private int number1;
    private int number2;

    public Gcd(int number1, int number2) {
        this.number1 = number1;
        this.number2 = number2;
    }

    public int getNumber1() {
        return number1;
    }

    public int getNumber2() {
        return number2;
    }

    public int calculateLCM() {
        // TODO: Write your code here
        if (number1 < -1 || number2 < 0) {
            return -1;
        } else if (number1 == 0 || number2 == 0) {
            return 0;
        }
        return (number1 * number2) / GCD(number1, number2);
    }

    public int GCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        Gcd n = new Gcd(n1, n2);
        System.out.println(n.calculateLCM());
    }


}