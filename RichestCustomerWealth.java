public class RichestCustomerWealth {

    // Account balances are nonnegative.
    public int maximumWealth(int[][] accounts) {
        int richest = 0;
        for (int[] customer : accounts) {
            int total = 0;
            for (int balance : customer) {
                total += balance;
            }
            richest = Math.max(richest, total);
        }
        return richest;
    }
}

// Time Complexity: O(n + b), where b is the total number of balances
// Space Complexity: O(1)
