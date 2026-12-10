package PrefixSuffixProblems;

import java.util.Scanner;

public class MaximumSuffixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int suffixSum = 0;
        int maxSuffixSum = Integer.MIN_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            suffixSum += arr[i];

            if (suffixSum > maxSuffixSum) {
                maxSuffixSum = suffixSum;
            }
        }

        System.out.println("Maximum Suffix Sum: " + maxSuffixSum);

        sc.close();
    }
}