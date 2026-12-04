class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int globmax=nums[0];

        int globmin=nums[0];

        int curmax=0;

        int curmin=0;

        int tot=0;

        for(int i=0;i<nums.length;i++)
        {
            curmax=Math.max(curmax+nums[i],nums[i]);

            curmin=Math.min(curmin+nums[i],nums[i]);

            tot+=nums[i];

            globmax=Math.max(globmax,curmax);

            globmin=Math.min(globmin,curmin);

        }
        return globmax>0?Math.max(globmax,tot-globmin):globmax;
    }
}