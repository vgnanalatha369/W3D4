package BasicArrayManipulation;

import java.util.Scanner;

public class AlternateOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Elements in Alternate Order:");

        for (int i = 0; i < n; i += 2) {
            System.out.print(arr[i] + " ");
        }

        for (int i = 1; i < n; i += 2) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}