package AdvancedArrayProblems;

import java.util.Scanner;

public class BestTimeToBuySellStock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Not enough days to make a transaction.");
            sc.close();
            return;
        }

        int[] prices = new int[n];

        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minimumPrice = prices[0];
        int maximumProfit = 0;

        int buyPrice = prices[0];
        int sellPrice = prices[0];

        for (int i = 1; i < n; i++) {

            int profit = prices[i] - minimumPrice;

            if (profit > maximumProfit) {
                maximumProfit = profit;
                buyPrice = minimumPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minimumPrice) {
                minimumPrice = prices[i];
            }
        }

        System.out.println("Maximum Profit: " + maximumProfit);

        if (maximumProfit > 0) {
            System.out.println("Buy Price: " + buyPrice);
            System.out.println("Sell Price: " + sellPrice);
        } else {
            System.out.println("No profitable transaction possible.");
        }

        sc.close();
    }
}