class Solution {
    public int uniquePathsWithObstacles(int[][] o) {
        int m=o.length;

        int n=o[0].length;

        int[][] dp=new int[m][n];

        for(int[] d : dp)
            Arrays.fill(d,-1);

        if(o[m-1][n-1]==1)
            return 0;    

        return help(0,0,o,dp);    
    }
    int help(int i,int j,int[][] o,int[][] dp)
    {
        if(i==o.length-1 && j==o[0].length-1)
            return 1;

        if(i>=o.length || j>=o[0].length || o[i][j]==1)
            return 0;

        if(dp[i][j]!=-1)
            return dp[i][j];

        int down=help(i+1,j,o,dp);

        int right=help(i,j+1,o,dp);

        return dp[i][j]=down+right;            
    }
}