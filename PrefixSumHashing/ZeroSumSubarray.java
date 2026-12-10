package PrefixSumHashing;

import java.util.HashSet;
import java.util.Scanner;

public class ZeroSumSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        int prefixSum = 0;
        boolean found = false;

        set.add(0);

        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];

            if (set.contains(prefixSum)) {
                found = true;
                break;
            }

            set.add(prefixSum);
        }

        if (found) {
            System.out.println("Zero Sum Subarray Exists");
        } else {
            System.out.println("Zero Sum Subarray Does Not Exist");
        }

        sc.close();
    }
}