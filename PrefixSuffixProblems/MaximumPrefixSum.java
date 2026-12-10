package PrefixSuffixProblems;

import java.util.Scanner;

public class MaximumPrefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int prefixSum = 0;
        int maxPrefixSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];

            if (prefixSum > maxPrefixSum) {
                maxPrefixSum = prefixSum;
            }
        }

        System.out.println("Maximum Prefix Sum: " + maxPrefixSum);

        sc.close();
    }
}