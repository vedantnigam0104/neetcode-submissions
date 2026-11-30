class Solution {
    public int longestCommonSubsequence(String t1, String t2) {
        int m=t1.length();

        int n=t2.length();

        int[][] dp=new int[m][n];

        for(int[] d : dp)
            Arrays.fill(d,-1);

        return help(0,0,t1,t2,dp);    
    }
    int help(int i,int j,String t1,String t2,int[][] dp)
    {
        if(i>=t1.length() || j>=t2.length())
            return 0;

        if(dp[i][j]!=-1)
            return dp[i][j];

        if(t1.charAt(i)==t2.charAt(j))
            return dp[i][j]=1 + help(i+1,j+1,t1,t2,dp);
        else
        {
            return dp[i][j]=Math.max(help(i+1,j,t1,t2,dp),help(i,j+1,t1,t2,dp));
        }            
    }
}
