package IntermediateArrayProblems;

import java.util.Scanner;

public class IntersectionOfArrays {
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

        System.out.println("Intersection of Two Arrays:");

        boolean found = false;

        for (int i = 0; i < n; i++) {
            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (arr1[i] == arr1[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = 0; j < m; j++) {
                    if (arr1[i] == arr2[j]) {
                        System.out.print(arr1[i] + " ");
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No common elements found.");
        }

        sc.close();
    }
}