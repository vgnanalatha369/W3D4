package PrefixSuffixProblems;

import java.util.Scanner;

public class LeftRightSum {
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

        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - arr[i];

            System.out.println("Index " + i);
            System.out.println("Left Sum: " + leftSum);
            System.out.println("Right Sum: " + rightSum);

            leftSum += arr[i];
        }

        sc.close();
    }
}