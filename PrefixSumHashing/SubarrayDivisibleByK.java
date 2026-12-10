package PrefixSumHashing;

import java.util.HashMap;
import java.util.Scanner;

public class SubarrayDivisibleByK {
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

        if (k == 0) {
            System.out.println("K must not be zero.");
            sc.close();
            return;
        }

        k = Math.abs(k);

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];

            int remainder = ((prefixSum % k) + k) % k;

            count += map.getOrDefault(remainder, 0);

            map.put(remainder, map.getOrDefault(remainder, 0) + 1);
        }

        System.out.println("Subarrays Divisible by K: " + count);

        sc.close();
    }
}