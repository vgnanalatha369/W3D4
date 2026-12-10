package IntermediateArrayProblems;

import java.util.Scanner;

public class UnionOfArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] arr2 = new int[m];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        int[] union = new int[n + m];
        int size = 0;

        for (int i = 0; i < n; i++) {
            boolean exists = false;

            for (int j = 0; j < size; j++) {
                if (union[j] == arr1[i]) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                union[size] = arr1[i];
                size++;
            }
        }

        for (int i = 0; i < m; i++) {
            boolean exists = false;

            for (int j = 0; j < size; j++) {
                if (union[j] == arr2[i]) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                union[size] = arr2[i];
                size++;
            }
        }

        System.out.println("Union of Two Arrays:");

        for (int i = 0; i < size; i++) {
            System.out.print(union[i] + " ");
        }

        sc.close();
    }
}