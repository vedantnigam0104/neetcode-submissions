class Solution {
    public int lastStoneWeightII(int[] stones) {
        int total = 0;

        for(int stone : stones)
            total += stone;

        int target = total / 2;

        int[][] dp = new int[stones.length][target + 1];

        for(int[] row : dp)
            Arrays.fill(row, -1);

        int sum = help(0, target, stones, dp);

        return total - 2 * sum;
    }

    int help(int i, int target, int[] stones, int[][] dp) {

        if(i == stones.length || target == 0)
            return 0;

        if(dp[i][target] != -1)
            return dp[i][target];

        int notTake = help(i + 1, target, stones, dp);

        int take = 0;

        if(stones[i] <= target)
            take = stones[i] + help(i + 1, target - stones[i], stones, dp);

        return dp[i][target] = Math.max(take, notTake);
    }
}