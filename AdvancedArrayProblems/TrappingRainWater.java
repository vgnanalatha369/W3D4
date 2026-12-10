package AdvancedArrayProblems;

import java.util.Scanner;

public class TrappingRainWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of buildings: ");
        int n = sc.nextInt();

        int[] height = new int[n];

        System.out.println("Enter building heights:");
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();

            if (height[i] < 0) {
                System.out.println("Building heights cannot be negative.");
                sc.close();
                return;
            }
        }

        int left = 0;
        int right = n - 1;

        int leftMax = 0;
        int rightMax = 0;

        long water = 0;

        while (left < right) {

            if (height[left] <= height[right]) {

                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }

                left++;

            } else {

                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }

                right--;
            }
        }

        System.out.println("Trapped Rain Water: " + water);

        sc.close();
    }
}