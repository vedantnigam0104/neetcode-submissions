class Solution {
    public boolean stoneGame(int[] piles) {
        int n=piles.length;

        int[][] dp=new int[n][n];

        for(int[] d : dp)
            Arrays.fill(d,-1);

        int sum=0;

        for(int p : piles)
            sum+=p;    

        int score=help(0,piles.length-1,piles,dp);

        return score>sum-score;    
    }
    int help(int l,int r,int[] piles,int[][] dp)
    {
        if(l>r)
            return 0;

        if(dp[l][r]!=-1)
            return dp[l][r];

        boolean even = (r - l) % 2 == 0;

        int left=even?piles[l]:0;

        int right=even?piles[r]:0;

        dp[l][r]=Math.max(help(l+1,r,piles,dp)+left,help(l,r-1,piles,dp)+right);

        return dp[l][r];        
    }
}