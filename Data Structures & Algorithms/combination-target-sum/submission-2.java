class Solution {
    int s=0;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();

        List<Integer> li=new ArrayList<>();

        help(0,nums,li,res,target);

        return res;
    }
    void help(int ind,int[] nums,List<Integer> li,List<List<Integer>> res,int tar)
    {       
        if(s==tar)
        {
            res.add(new ArrayList<>(li));

            return;
        }

        if(ind>=nums.length || s>tar)
            return;

        s+=nums[ind];

        li.add(nums[ind]);

        help(ind,nums,li,res,tar);

        s-=nums[ind];

        li.remove(li.size()-1);

        help(ind+1,nums,li,res,tar);
    }
}
