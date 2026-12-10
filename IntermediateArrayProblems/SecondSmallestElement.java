package IntermediateArrayProblems;

import java.util.Scanner;

public class SecondSmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Second smallest element does not exist.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];

                if (secondSmallest != Integer.MAX_VALUE) {
                    found = true;
                }
            } else if (arr[i] > smallest &&
                       (!found || arr[i] < secondSmallest)) {
                secondSmallest = arr[i];
                found = true;
            }
        }

        if (found) {
            System.out.println("Second Smallest Element: " + secondSmallest);
        } else {
            System.out.println("Second smallest distinct element does not exist.");
        }

        sc.close();
    }
}