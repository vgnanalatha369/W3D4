package ArrayOptimization;

import java.util.HashMap;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target K: ");
        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            int required = k - arr[i];

            if (map.containsKey(required)) {
                System.out.println("Pair Found:");
                System.out.println("Elements: " + required + " and " + arr[i]);
                System.out.println("Indices: " + map.get(required) + " and " + i);

                found = true;
                break;
            }

            map.put(arr[i], i);
        }

        if (!found) {
            System.out.println("No pair found.");
        }

        sc.close();
    }
}