class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;

        int s=0;

        for(int i : nums)
            s+=i;

        if(Math.abs(target)>s)
            return 0;

        if((target+s)%2!=0)
            return 0;

        int totsum=(target+s)/2;            

        int[][] dp=new int[n][totsum+1];

        for(int[] d : dp)
            Arrays.fill(d,-1);

        return help(0,nums,totsum,dp);    
    }
    int help(int ind,int[] nums,int target,int[][] dp)
    {
        if(ind==nums.length-1)
        {
            if(target==0 && nums[ind]==0)
                return 2;
             if(target==0 || nums[ind]==target)
                return 1;

             return 0;       
        }

        if(dp[ind][target]!=-1)
            return dp[ind][target];

        int add=help(ind+1,nums,target,dp);

        int sub=0;

        if(target>=nums[ind])
            sub=help(ind+1,nums,target-nums[ind],dp);

        return dp[ind][target]=add + sub;                
    }
}
