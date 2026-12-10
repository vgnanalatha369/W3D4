package PrefixSumHashing;

import java.util.HashMap;
import java.util.Scanner;

public class LongestEqualZerosOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter binary array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;
        int maxLength = 0;
        int start = -1;
        int end = -1;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) {
                sum -= 1;
            } else {
                sum += 1;
            }

            if (map.containsKey(sum)) {
                int length = i - map.get(sum);

                if (length > maxLength) {
                    maxLength = length;
                    start = map.get(sum) + 1;
                    end = i;
                }
            } else {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Subarray Length: " + maxLength);

        if (maxLength > 0) {
            System.out.println("Start Index: " + start);
            System.out.println("End Index: " + end);
        }

        sc.close();
    }
}