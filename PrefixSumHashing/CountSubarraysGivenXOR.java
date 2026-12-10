package PrefixSumHashing;

import java.util.HashMap;
import java.util.Scanner;

public class CountSubarraysGivenXOR {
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

        map.put(0, 1);

        int xor = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            xor = xor ^ arr[i];

            int required = xor ^ k;

            if (map.containsKey(required)) {
                count += map.get(required);
            }

            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        System.out.println("Subarrays with Given XOR: " + count);

        sc.close();
    }
}