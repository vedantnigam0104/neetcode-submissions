class Solution {
    public int minPathSum(int[][] grid) {
        int m=grid.length;

        int n=grid[0].length;

        int[][] dp=new int[m][n];

        for(int[] d : dp)
            Arrays.fill(d,-1);

        return help(0,0,grid,dp);    
    }
    int help(int i,int j,int[][] grid,int[][] dp)
    {
        if(i==grid.length-1 && j==grid[0].length-1)
            return grid[i][j];

        if(i>=grid.length || j>=grid[0].length)
            return Integer.MAX_VALUE;

        if(dp[i][j]!=-1)
            return dp[i][j];

        int down=help(i+1,j,grid,dp);

        int right=help(i,j+1,grid,dp);

        return dp[i][j]=grid[i][j] + Math.min(down,right);            
    }
}