package BasicArrayManipulation;

import java.util.Scanner;

public class FindAllIndices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target K: ");
        int k = sc.nextInt();

        boolean found = false;

        System.out.println("Indices where " + k + " appears:");

        for (int i = 0; i < n; i++) {
            if (arr[i] == k) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Element not found.");
        }

        sc.close();
    }
}