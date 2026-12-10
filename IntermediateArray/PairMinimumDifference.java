package IntermediateArrayProblems;

import java.util.Scanner;

public class PairMinimumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("At least two elements are required.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int minDifference = Integer.MAX_VALUE;
        int first = arr[0];
        int second = arr[1];

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                long difference = Math.abs((long) arr[i] - arr[j]);

                if (difference < minDifference) {
                    minDifference = (int) difference;
                    first = arr[i];
                    second = arr[j];
                }
            }
        }

        System.out.println("Pair with Minimum Difference:");
        System.out.println(first + " and " + second);
        System.out.println("Minimum Difference: " + minDifference);

        sc.close();
    }
}