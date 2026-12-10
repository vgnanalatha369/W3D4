package PrefixSuffixProblems;

import java.util.Scanner;

public class EqualSumSplit {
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
        boolean found = false;

        for (int i = 0; i < n - 1; i++) {
            leftSum += arr[i];

            int rightSum = totalSum - leftSum;

            if (leftSum == rightSum) {
                System.out.println("Array can be split into two equal sum parts.");
                System.out.println("Split Index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Array cannot be split into two equal sum parts.");
        }

        sc.close();
    }
}