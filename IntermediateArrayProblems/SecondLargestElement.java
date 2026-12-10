package IntermediateArrayProblems;

import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Second largest element does not exist.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];

                if (secondLargest != Integer.MIN_VALUE) {
                    found = true;
                }
            } else if (arr[i] < largest &&
                       (!found || arr[i] > secondLargest)) {
                secondLargest = arr[i];
                found = true;
            }
        }

        if (found) {
            System.out.println("Second Largest Element: " + secondLargest);
        } else {
            System.out.println("Second largest distinct element does not exist.");
        }

        sc.close();
    }
}