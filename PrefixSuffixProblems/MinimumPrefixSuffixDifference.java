package PrefixSuffixProblems;

import java.util.Scanner;

public class MinimumPrefixSuffixDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int totalSum = 0;

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }

        int leftSum = 0;
        int minDifference = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - arr[i];

            int difference = Math.abs(leftSum - rightSum);

            if (difference < minDifference) {
                minDifference = difference;
                minIndex = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Index: " + minIndex);
        System.out.println("Minimum Difference: " + minDifference);

        sc.close();
    }
}