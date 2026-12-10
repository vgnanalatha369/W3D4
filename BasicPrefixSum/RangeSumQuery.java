package BasicPrefixSum;

import java.util.Scanner;

public class RangeSumQuery {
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

        System.out.print("Enter number of queries: ");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            System.out.print("Enter L and R: ");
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

                System.out.println("Range Sum: " + sum);
            }
        }

        sc.close();
    }
}