class Solution {
    private int waysToClimbStairs(int n, int[] dp)
    {
        if(n == 1 || n == 0)
        return dp[n] = 1;

        if(dp[n] != -1)
        return dp[n];

        return dp[n] = waysToClimbStairs(n - 1, dp) + waysToClimbStairs(n - 2, dp);

    }
    public int climbStairs(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1); // N 
        return waysToClimbStairs(n, dp);
    }
}
// TC : N + N => O(2N)
// SC : N(DP Array) + N(Recursive Stack Space)
