package Task3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        onlyEvenNumbers(array);
    }

    private static void onlyEvenNumbers (int[] array) {
        for (int b : array) {
            if (b % 2 == 0) {
                System.out.println(b);
            }
        }
    }
}
