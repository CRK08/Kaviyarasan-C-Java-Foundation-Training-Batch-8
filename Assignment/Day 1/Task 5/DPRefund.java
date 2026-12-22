/*Limitation of Greedy:
Using denominations [1, 3, 4] for an amount of 6, Greedy selects 4 + 1 + 1, 
requiring 3 coins. However, the optimal solution is 3 + 3, requiring only 2 coins. */

import java.util.*;
public class DPRefund {
    static int minCoins(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (coins[j] <= i) {
                    dp[i] = Math.min(
                        dp[i],
                        1 + dp[i - coins[j]]
                    );
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
    public static void main(String[] args) {
        int amount = 6;
        int[] coins = {1, 3, 4};
        long start = System.nanoTime();
        System.out.println("Minimum Coins: " +minCoins(amount,coins));
        long end = System.nanoTime();
        System.out.println("Dynamic Programming Performance: " + (end - start) + " ns");
    }
}