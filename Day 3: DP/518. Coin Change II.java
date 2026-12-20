class Solution {
    private int countCombinations(int index, int[] coins, int amount, int[][] dp)
    {
        if(index == coins.length)
        return 0;

        if(amount == 0){ // Base-Condition
           return 1;
        }

        if(dp[index][amount] != -1)
        return dp[index][amount];

        int take = 0, notTake = 0;
        // Take 
        if(coins[index] <= amount)
        {
            take = countCombinations(index, coins, amount - coins[index], dp);  
        }
        // Not-Take
        notTake = countCombinations(index + 1, coins, amount, dp);  
        return dp[index][amount] = take + notTake;
    }
    public int change(int amount, int[] coins) {
        if(amount == 0)
        return 1;
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        // Initialize DP Array
        for(int i = 0; i < n; i++)
        {
            Arrays.fill(dp[i], -1);
        }
        return countCombinations(0, coins, amount, dp);    
    }
}
// TC : N * M(Amount) + N * M(DP initialization)
// SC : N * M(DP Array) + M + N(Recursive Stack Space)
