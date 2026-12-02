class Solution {
    public int minDistance(String word1, String word2) {
       int m=word1.length();

       int n=word2.length();

       int[][] dp=new int[m][n];

       for(int[] d : dp)
        Arrays.fill(d,-1);

       return help(0,0,word1,word2,dp); 
    }
    int help(int i,int j,String w1,String w2,int[][] dp)
    {
        if(i==w1.length())
            return w2.length()-j;

        if(j==w2.length())
            return w1.length()-i;

        if(dp[i][j]!=-1)
            return dp[i][j];    

        if(w1.charAt(i)==w2.charAt(j))
            return dp[i][j]=help(i+1,j+1,w1,w2,dp); 
        else
        {
            int add=1 + help(i+1,j,w1,w2,dp);

            int del=1 + help(i,j+1,w1,w2,dp);

            int rep=1 + help(i+1,j+1,w1,w2,dp);

            return dp[i][j]=Math.min(add,Math.min(del,rep));
        }           
    }
}
