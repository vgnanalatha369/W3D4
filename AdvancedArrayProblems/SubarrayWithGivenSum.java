package AdvancedArrayProblems;

import java.util.Scanner;

public class SubarrayWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter non-negative array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] < 0) {
                System.out.println("Only non-negative numbers are allowed.");
                sc.close();
                return;
            }
        }

        System.out.print("Enter target sum K: ");
        int k = sc.nextInt();

        int left = 0;
        long sum = 0;
        boolean found = false;

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (sum > k && left <= right) {
                sum -= arr[left];
                left++;
            }

            if (sum == k) {
                System.out.println("Subarray Found:");
                System.out.println("Starting Index: " + left);
                System.out.println("Ending Index: " + right);

                for (int i = left; i <= right; i++) {
                    System.out.print(arr[i] + " ");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found.");
        }

        sc.close();
    }
}