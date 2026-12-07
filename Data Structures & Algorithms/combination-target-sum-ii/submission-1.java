class Solution {
    //int s=0;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<List<Integer>> res=new ArrayList<>();

        List<Integer> li=new ArrayList<>();

        help(0,candidates,res,li,target,0);

        return res;
    }
    void help(int ind,int[] nums,List<List<Integer>> res,List<Integer> li,int tar,int s)
    {
        if(s==tar)
        {
            res.add(new ArrayList<>(li));

            return;
        }

        if(ind>=nums.length || s>tar)
            return;

        li.add(nums[ind]);

        help(ind+1,nums,res,li,tar,s+nums[ind]);

        //s-=nums[ind];    

        li.remove(li.size()-1);

        while(ind+1<nums.length && nums[ind]==nums[ind+1])
        {
            ind++;
        }
        help(ind+1,nums,res,li,tar,s);
    }
}
