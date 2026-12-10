package AdvancedArrayProblems;

import java.util.Scanner;

public class MaximumProductSubarray {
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

        long maximum = arr[0];
        long minimum = arr[0];
        long answer = arr[0];

        for (int i = 1; i < n; i++) {
            long num = arr[i];

            if (num < 0) {
                long temp = maximum;
                maximum = minimum;
                minimum = temp;
            }

            maximum = Math.max(num, maximum * num);
            minimum = Math.min(num, minimum * num);

            answer = Math.max(answer, maximum);
        }

        System.out.println("Maximum Product Subarray: " + answer);

        sc.close();
    }
}