package ArrayOptimization;

import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Maximum difference cannot be calculated.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int minimum = arr[0];
        int maxDifference = arr[1] - arr[0];

        for (int j = 1; j < n; j++) {

            int difference = arr[j] - minimum;

            if (difference > maxDifference) {
                maxDifference = difference;
            }

            if (arr[j] < minimum) {
                minimum = arr[j];
            }
        }

        System.out.println("Maximum Difference: " + maxDifference);

        sc.close();
    }
}