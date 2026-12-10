package BasicPrefixSum;

import java.util.Arrays;
import java.util.Scanner;

public class UpdatePrefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] prefix = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Original Prefix Sum: " + Arrays.toString(prefix));

        System.out.print("Enter index to update: ");
        int index = sc.nextInt();

        if (index < 0 || index >= n) {
            System.out.println("Invalid index");
        } else {
            System.out.print("Enter new value: ");
            arr[index] = sc.nextInt();

            prefix[0] = arr[0];

            for (int i = 1; i < n; i++) {
                prefix[i] = prefix[i - 1] + arr[i];
            }

            System.out.println("Updated Array: " + Arrays.toString(arr));
            System.out.println("Updated Prefix Sum: " + Arrays.toString(prefix));

            System.out.print("Enter L and R for range sum: ");
            int l = sc.nextInt();
            int r = sc.nextInt();

            if (l < 0 || r >= n || l > r) {
                System.out.println("Invalid range");
            } else {
                int sum;

                if (l == 0) {
                    sum = prefix[r];
                } else {
                    sum = prefix[r] - prefix[l - 1];
                }

                System.out.println("Updated Range Sum: " + sum);
            }
        }

        sc.close();
    }
}