package BasicArrayManipulation;

import java.util.Scanner;

public class DifferenceMaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Array is empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maximum = arr[0];
        int minimum = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > maximum) {
                maximum = arr[i];
            }

            if (arr[i] < minimum) {
                minimum = arr[i];
            }
        }

        int difference = maximum - minimum;

        System.out.println("Maximum Element: " + maximum);
        System.out.println("Minimum Element: " + minimum);
        System.out.println("Difference: " + difference);

        sc.close();
    }
}