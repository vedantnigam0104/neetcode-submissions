class Solution {
    public List<List<Integer>> subsets(int[] nums) {
      List<List<Integer>> res=new ArrayList<>();

      List<Integer> li=new ArrayList<>();

      help(0,nums,li,res);

      return res;  
    }
    void help(int ind,int[] nums,List<Integer> li,List<List<Integer>> res)
    {
        if(ind>=nums.length)
        {
            res.add(new ArrayList<>(li));

            return;
        }

        li.add(nums[ind]);

        help(ind+1,nums,li,res);

        li.remove(li.size()-1);

        help(ind+1,nums,li,res);
    }
}
