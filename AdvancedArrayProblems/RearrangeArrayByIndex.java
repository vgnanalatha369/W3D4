package AdvancedArrayProblems;

import java.util.Scanner;

public class RearrangeArrayByIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] result = new int[n];

        boolean[] used = new boolean[n];

        System.out.println("Enter target indices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] < 0 || arr[i] >= n || used[arr[i]]) {
                System.out.println("Invalid target indices.");
                sc.close();
                return;
            }

            used[arr[i]] = true;
        }

        for (int i = 0; i < n; i++) {
            result[arr[i]] = i;
        }

        System.out.println("Rearranged Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}