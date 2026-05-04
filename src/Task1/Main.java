package Task1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        compare(a, b);
        addition(a, b);
        subtraction(a, b);
        multiplication(a, b);
        division(a, b);
    }

    private static void compare(int a, int b) {
        if (a > b) {
            System.out.println("a > b");
        }
        if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }
    }

    private static void addition(int a, int b) {
        System.out.println(a + b);
    }

    private static void subtraction(int a, int b) {
        System.out.println(a - b);
    }

    private static void multiplication(int a, int b) {
        System.out.println(a * b);
    }

    private static void division(int a, int b) {
        double c = (double) a / b;
        System.out.println(c);
    }
}
