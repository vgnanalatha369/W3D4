package PrefixSumHashing;

import java.util.HashMap;
import java.util.Scanner;

public class LongestSubarraySumK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];

            if (prefixSum == k) {
                maxLength = i + 1;
            }

            int remaining = prefixSum - k;

            if (map.containsKey(remaining)) {
                int length = i - map.get(remaining);
                maxLength = Math.max(maxLength, length);
            }

            map.putIfAbsent(prefixSum, i);
        }

        System.out.println("Longest Subarray Length: " + maxLength);

        sc.close();
    }
}