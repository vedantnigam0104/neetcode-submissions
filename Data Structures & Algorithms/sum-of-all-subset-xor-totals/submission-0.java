class Solution {
    int s=0;
    public int subsetXORSum(int[] nums) {
        help(0,nums,0);

        return s;
    }
    void help(int i,int[] nums,int xor)
    {
        if(i==nums.length)
        {
            s+=xor;

            return;
        }

        help(i+1,nums,xor^nums[i]);

        help(i+1,nums,xor);
    }
}