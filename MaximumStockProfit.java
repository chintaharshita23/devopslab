import java.util.Scanner;

public class MaximumStockProfit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of days
        int n = sc.nextInt();

        // Stock prices
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        // If less than 2 days, profit is 0
        if (n < 2) {
            System.out.println(0);
            return;
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        // Traverse prices from day 2 onwards
        for (int i = 1; i < n; i++) {

            // Update minimum price (best day to buy)
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                // Calculate profit if sold today
                int profit = prices[i] - minPrice;
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }

        // Output maximum profit
        System.out.println(maxProfit);

        sc.close();
    }
}
