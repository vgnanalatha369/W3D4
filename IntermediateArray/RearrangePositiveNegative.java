package IntermediateArrayProblems;

import java.util.Scanner;

public class RearrangePositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] positive = new int[n];
        int[] negative = new int[n];

        int p = 0;
        int q = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                positive[p] = arr[i];
                p++;
            } else if (arr[i] < 0) {
                negative[q] = arr[i];
                q++;
            }
        }

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < p && j < q) {
            arr[k] = positive[i];
            k++;
            i++;

            arr[k] = negative[j];
            k++;
            j++;
        }

        while (i < p) {
            arr[k] = positive[i];
            k++;
            i++;
        }

        while (j < q) {
            arr[k] = negative[j];
            k++;
            j++;
        }

        System.out.println("Rearranged Array:");

        for (int x = 0; x < n; x++) {
            System.out.print(arr[x] + " ");
        }

        sc.close();
    }
}