import java.util.Scanner;

public class AgroChainKnapsack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of crops: ");
        int n = sc.nextInt();

        int[] profit = new int[n];
        int[] storage = new int[n];

        System.out.println("Enter profit and storage required for each crop:");

        for (int i = 0; i < n; i++) {
            System.out.print("Crop " + (i + 1) + " Profit: ");
            profit[i] = sc.nextInt();

            System.out.print("Crop " + (i + 1) + " Storage: ");
            storage[i] = sc.nextInt();
        }

        System.out.print("Enter warehouse capacity: ");
        int capacity = sc.nextInt();

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {

                if (i == 0 || w == 0)
                    dp[i][w] = 0;

                else if (storage[i - 1] <= w)
                    dp[i][w] = Math.max(
                            profit[i - 1] + dp[i - 1][w - storage[i - 1]],
                            dp[i - 1][w]);

                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        System.out.println("\nMaximum Profit = ₹" + dp[n][capacity]);

        sc.close();
    }
}