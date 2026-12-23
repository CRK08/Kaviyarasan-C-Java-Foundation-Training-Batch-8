public class GreedyRefund {
    static void greedy(int amount, int[] coins) {
        int count = 0;
        for (int i = 0; i < coins.length; i++) {
            int num = amount / coins[i];
            if (num > 0) {
                System.out.println(coins[i] + " x " + num);
                count += num;
                amount = amount % coins[i];
            }
        }
        System.out.println("Total Notes/Coins: " + count);
    }
    public static void main(String[] args) {
        int amount = 93;
        int[] coins = {50, 20, 10, 5, 2, 1};
        long start = System.nanoTime();
        greedy(amount, coins);
        long end = System.nanoTime();
        System.out.println("Greedy Approach Performance: " + (end - start) + " ns");
    }
}
/*Limitation of Greedy:
Using denominations [1, 3, 4] for an amount of 6, Greedy selects 4 + 1 + 1, 
requiring 3 coins. However, the optimal solution is 3 + 3, requiring only 2 coins. */