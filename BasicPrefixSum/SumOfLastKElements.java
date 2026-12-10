package BasicPrefixSum;

import java.util.Scanner;

public class SumOfLastKElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] suffix = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        suffix[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid K");
        } else {
            System.out.println("Sum of last " + k + " elements: " + suffix[n - k]);
        }

        sc.close();
    }
}