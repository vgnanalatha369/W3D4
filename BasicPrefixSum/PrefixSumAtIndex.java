package BasicPrefixSum;

import java.util.Scanner;

public class PrefixSumAtIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter index K: ");
        int k = sc.nextInt();

        if (k < 0 || k >= n) {
            System.out.println("Invalid index");
        } else {
            int sum = 0;

            for (int i = 0; i <= k; i++) {
                sum += arr[i];
            }

            System.out.println("Prefix Sum at index " + k + ": " + sum);
        }

        sc.close();
    }
}