package ArrayOperations;

import java.util.Scanner;

public class SearchElement {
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

        int index = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == k) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Element Found");
            System.out.println("Index: " + index);
        } else {
            System.out.println("Element Not Found");
        }

        sc.close();
    }
}